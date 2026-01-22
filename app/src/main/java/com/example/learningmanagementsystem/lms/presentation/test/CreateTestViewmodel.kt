package com.example.learningmanagementsystem.lms.presentation.test

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.lms.data.local.QuestionInsert
import com.example.learningmanagementsystem.lms.domain.use_case.test.PublishTestUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateTestViewModel(
    savedStateHandle: SavedStateHandle,
    private val publishTest: PublishTestUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CreateTestUiState())
    val state: StateFlow<CreateTestUiState> = _state.asStateFlow()

    private val _uiEvents = Channel<CreateTestUiEvent>(Channel.BUFFERED)
    val uiEvents: Flow<CreateTestUiEvent> = _uiEvents.receiveAsFlow()

    fun onEvent(e: CreateTestEvent) {
        when (e) {
            is CreateTestEvent.SetCourse ->
                _state.update { it.copy(courseId = e.courseId) }

            is CreateTestEvent.TitleChanged ->
                _state.update { it.copy(title = e.v) }

            is CreateTestEvent.DescriptionChanged ->
                _state.update { it.copy(description = e.v) }

            is CreateTestEvent.DurationChanged ->
                _state.update { it.copy(durationMinutes = e.v.coerceAtLeast(1)) }

            CreateTestEvent.AddQuestion ->
                _state.update { it.copy(questions = it.questions + QuestionForm()) }

            is CreateTestEvent.QuestionTextChanged ->
                _state.update { s ->
                    s.copy(questions = s.questions.mapIndexed { i, q ->
                        if (i == e.qIndex) q.copy(text = e.v) else q
                    })
                }

            is CreateTestEvent.AddOption ->
                _state.update { s ->
                    s.copy(questions = s.questions.mapIndexed { i, q ->
                        if (i == e.qIndex) q.copy(options = q.options + "") else q
                    })
                }

            is CreateTestEvent.OptionTextChanged ->
                _state.update { s ->
                    s.copy(questions = s.questions.mapIndexed { qi, q ->
                        if (qi != e.qIndex) q
                        else q.copy(options = q.options.mapIndexed { oi, opt ->
                            if (oi == e.optIndex) e.v else opt
                        })
                    })
                }

            is CreateTestEvent.CorrectChanged ->
                _state.update { s ->
                    s.copy(questions = s.questions.mapIndexed { i, q ->
                        if (i == e.qIndex) q.copy(correctIndex = e.correctIndex) else q
                    })
                }

            CreateTestEvent.PublishClicked -> publish()

            CreateTestEvent.ClearError ->
                _state.update { it.copy(isError = false) }
        }
    }

    private fun publish() {
        val s = _state.value
        val courseId = s.courseId

        if (courseId == null) {
            viewModelScope.launch { _uiEvents.send(CreateTestUiEvent.ShowMessage("Missing courseId")) }
            return
        }

        val title = s.title.trim()
        if (title.isEmpty()) {
            viewModelScope.launch { _uiEvents.send(CreateTestUiEvent.ShowMessage("Test name required")) }
            return
        }

        if (s.questions.isEmpty()) {
            viewModelScope.launch { _uiEvents.send(CreateTestUiEvent.ShowMessage("Add at least 1 question")) }
            return
        }

        val invalidIndex = s.questions.indexOfFirst { q ->
            q.text.trim().isEmpty() ||
                    q.options.size < 2 ||
                    q.options.any { it.trim().isEmpty() } ||
                    q.correctIndex !in q.options.indices
        }
        if (invalidIndex != -1) {
            viewModelScope.launch { _uiEvents.send(CreateTestUiEvent.ShowMessage("Question ${invalidIndex + 1} is incomplete")) }
            return
        }

        _state.update { it.copy(isPublishing = true) }

        viewModelScope.launch {
            runCatching {
                publishTest(
                    courseId = courseId,
                    title = title,
                    description = s.description.trim(),
                    durationMinutes = s.durationMinutes,
                    questions = s.questions.map { q ->
                        QuestionInsert(
                            text = q.text.trim(),
                            options = q.options.map { it.trim() },
                            correctOptionIndex = q.correctIndex
                        )
                    }
                )
            }.onSuccess { testId ->
                _state.update { it.copy(isPublishing = false) }
                _uiEvents.send(CreateTestUiEvent.Published(testId))
                _uiEvents.send(CreateTestUiEvent.ShowMessage("Test published"))
            }.onFailure { t ->
                _state.update { it.copy(isPublishing = false) }
                _uiEvents.send(CreateTestUiEvent.ShowMessage(t.message ?: "Publish failed"))
            }
        }
    }
}
