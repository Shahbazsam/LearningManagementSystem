package com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen

import com.example.learningmanagementsystem.lms.domain.model.CourseResponseModel

data class TeacherMainScreenState(
    val course: List<CourseResponseModel> = emptyList(),
    val title: String = "",
    val titleError: String? = null,
    val description: String = "",
    val descriptionError: String? = null,
    val isLoading: Boolean = true,
    val isError: Boolean= false,
    val isMakingCourseLoading: Boolean = false,

    val isMakingCourse: Boolean = false
)
