package com.example.learningmanagementsystem.lms.presentation.student_graph.test

sealed interface CourseTestsEvent {
    data class SetCourse(val courseId: Long) : CourseTestsEvent
    data class StartTestClicked(val testId: Long) : CourseTestsEvent
    data object OpenHistory : CourseTestsEvent
}

sealed interface CourseTestsUiEvent {
    data class NavigateToAttempt(val attemptId: Long) : CourseTestsUiEvent
    data class ShowMessage(val message: String) : CourseTestsUiEvent
}