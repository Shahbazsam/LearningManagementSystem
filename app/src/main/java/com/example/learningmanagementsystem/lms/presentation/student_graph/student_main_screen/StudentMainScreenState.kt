package com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen

import com.example.learningmanagementsystem.lms.domain.model.CourseResponseModel

data class StudentMainScreenState(
    val course: List<CourseResponseModel> = emptyList(),
    val invitationCode: String = "",
    val isLoading: Boolean = true,
    val isError: Boolean = false,

    val isJoinIngCourse: Boolean = false,
)
