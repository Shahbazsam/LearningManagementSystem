package com.example.learningmanagementsystem.lms.presentation.student_graph.test

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CourseTestsViewModel(
    private val lmsUseCases: LMSUseCases
): ViewModel() {
    private val _state = MutableStateFlow(CourseTestsState())
    val state: StateFlow<CourseTestsState> = _state.asStateFlow()

    private val _uiEvents = Channel<CourseTestsUiEvent>(Channel.BUFFERED)
    val uiEvents: Flow<CourseTestsUiEvent> = _uiEvents.receiveAsFlow()

    fun onEvent(e: CourseTestsEvent) {
        when (e) {
            is CourseTestsEvent.SetCourse -> {
                _state.update { it.copy(courseId = e.courseId, isLoading = true) }
                collectData(e.courseId)
            }

            is CourseTestsEvent.StartTestClicked -> start(e.testId)

            CourseTestsEvent.OpenHistory -> {
                // you can navigate to history screen if you want separate screen
            }
        }
    }

    private fun collectData(courseId: Long) {
        viewModelScope.launch {
            lmsUseCases.observeCourseTests(courseId).collect { tests ->
                _state.update { it.copy(tests = tests, isLoading = false, isError = false) }
            }
        }
        viewModelScope.launch {
            lmsUseCases.observeAttemptHistory(courseId).collect { history ->
                _state.update { it.copy(history = history) }
            }
        }
    }

    private fun start(testId: Long) {
        val courseId = _state.value.courseId ?: return
        viewModelScope.launch {
            runCatching {
                val now = System.currentTimeMillis()
                lmsUseCases.startAttempt(courseId, testId, now)
            }.onSuccess { attemptId ->
                _uiEvents.send(CourseTestsUiEvent.NavigateToAttempt(attemptId))
            }.onFailure {
                _uiEvents.send(CourseTestsUiEvent.ShowMessage(it.message ?: "Failed to start test"))
            }
        }
    }
}