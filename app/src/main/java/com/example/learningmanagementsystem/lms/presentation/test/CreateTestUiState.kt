package com.example.learningmanagementsystem.lms.presentation.test

data class CreateTestUiState(
    val courseId: Long? = null,
    val title: String = "",
    val description: String = "",
    val durationMinutes: Int = 10,
    val questions: List<QuestionForm> = emptyList(),
    val isPublishing: Boolean = false,
    val isError: Boolean = false,
)

data class QuestionForm(
    val text: String = "",
    val options: List<String> = listOf("", ""), // start with 2 options
    val correctIndex: Int = 0
)
