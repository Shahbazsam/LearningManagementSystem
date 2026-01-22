package com.example.learningmanagementsystem.lms.presentation.test

sealed interface CreateTestEvent {
    data class SetCourse(val courseId: Long) : CreateTestEvent

    data class TitleChanged(val v: String) : CreateTestEvent
    data class DescriptionChanged(val v: String) : CreateTestEvent
    data class DurationChanged(val v: Int) : CreateTestEvent

    data object AddQuestion : CreateTestEvent
    data class QuestionTextChanged(val qIndex: Int, val v: String) : CreateTestEvent
    data class AddOption(val qIndex: Int) : CreateTestEvent
    data class OptionTextChanged(val qIndex: Int, val optIndex: Int, val v: String) : CreateTestEvent
    data class CorrectChanged(val qIndex: Int, val correctIndex: Int) : CreateTestEvent

    data object PublishClicked : CreateTestEvent
    data object ClearError : CreateTestEvent
}

sealed interface CreateTestUiEvent {
    data class ShowMessage(val message: String) : CreateTestUiEvent
    data class Published(val testId: Long) : CreateTestUiEvent
}