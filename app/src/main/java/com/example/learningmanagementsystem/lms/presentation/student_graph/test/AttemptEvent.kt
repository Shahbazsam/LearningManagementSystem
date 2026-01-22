package com.example.learningmanagementsystem.lms.presentation.student_graph.test

sealed interface AttemptEvent {
    data class SetAttempt(val attemptId: Long) : AttemptEvent
    data class SelectOption(val questionId: Long, val optionIndex: Int) : AttemptEvent
    data object SubmitClicked : AttemptEvent
}

sealed interface AttemptUiEvent {
    data class ShowMessage(val message: String) : AttemptUiEvent
    data class Finished(val score: Int, val total: Int) : AttemptUiEvent
}