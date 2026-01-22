package com.example.learningmanagementsystem.lms.presentation.student_graph.test

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.lms.data.local.AttemptStatus
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AttemptTestViewModel(
    private val lmsUseCases: LMSUseCases
) : ViewModel() {
    private val _state = MutableStateFlow<AttemptState>(AttemptState())
    val state: StateFlow<AttemptState> = _state.asStateFlow()

    private val _uiEvents = Channel<AttemptUiEvent>(Channel.BUFFERED)
    val uiEvents: Flow<AttemptUiEvent> = _uiEvents.receiveAsFlow()

    private var tickerJob: Job? = null

    fun onEvent(e: AttemptEvent) {
        when (e) {
            is AttemptEvent.SetAttempt -> load(e.attemptId)
            is AttemptEvent.SelectOption -> select(e.questionId, e.optionIndex)
            AttemptEvent.SubmitClicked -> submit(expired = false)
        }
    }

    private fun load(attemptId: Long) {
        viewModelScope.launch {
            runCatching { lmsUseCases.loadAttemptSession(attemptId) }
                .onSuccess { s ->
                    val now = System.currentTimeMillis()
                    val remaining = ((s.attempt.endsAtEpochMs - now) / 1000).coerceAtLeast(0)

                    val locked = s.attempt.status != AttemptStatus.IN_PROGRESS || remaining <= 0
                    _state.value = AttemptState(
                        isLoading = false,
                        isLocked = locked,
                        attemptId = attemptId,
                        title = s.test.title,
                        durationMinutes = s.test.durationMinutes,
                        endsAtEpochMs = s.attempt.endsAtEpochMs,
                        questions = s.questions,
                        optionsByQuestionId = s.optionsByQuestionId,
                        selectedByQuestionId = s.answersByQuestionId,
                        remainingSeconds = remaining,
                        score = s.attempt.score,
                        total = s.attempt.total
                    )

                    startTicker()
                    if (!locked && remaining <= 0L) submit(expired = true)
                }
                .onFailure {
                    _uiEvents.send(
                        AttemptUiEvent.ShowMessage(
                            it.message ?: "Failed to load attempt"
                        )
                    )
                }
        }
    }

    private fun startTicker() {
        tickerJob?.cancel()
        tickerJob = viewModelScope.launch {
            while (true) {
                val s = _state.value
                if (s.isLoading || s.isLocked) break

                val now = System.currentTimeMillis()
                val remaining = ((s.endsAtEpochMs - now) / 1000).coerceAtLeast(0)
                _state.update { it.copy(remainingSeconds = remaining) }

                if (remaining <= 0) {
                    submit(expired = true)
                    break
                }
                delay(1000)
            }
        }
    }

    private fun select(questionId: Long, optionIndex: Int) {
        val s = _state.value
        val attemptId = s.attemptId ?: return
        if (s.isLocked) return

        _state.update {
            it.copy(selectedByQuestionId = it.selectedByQuestionId + (questionId to optionIndex))
        }

        // Persist so it survives leaving the screen
        viewModelScope.launch { lmsUseCases.saveAttemptAnswer(attemptId, questionId, optionIndex) }
    }

    private fun submit(expired: Boolean) {
        val attemptId = _state.value.attemptId ?: return
        if (_state.value.isLocked && _state.value.score != null) return

        _state.update { it.copy(isLocked = true) }

        viewModelScope.launch {
            runCatching {
                val now = System.currentTimeMillis()
                lmsUseCases.submitAttempt(attemptId, now, expired)
            }.onSuccess { (score, total) ->
                _state.update { it.copy(score = score, total = total, isLocked = true) }
                _uiEvents.send(AttemptUiEvent.Finished(score, total))
            }.onFailure {
                _uiEvents.send(AttemptUiEvent.ShowMessage(it.message ?: "Submit failed"))
            }
        }
    }
}