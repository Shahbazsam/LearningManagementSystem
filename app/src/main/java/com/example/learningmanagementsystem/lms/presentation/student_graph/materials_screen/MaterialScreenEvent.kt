package com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen

sealed interface MaterialScreenEvent {
    data class OnCourseIdChanged(val courseId : Int) : MaterialScreenEvent
    object Retry : MaterialScreenEvent
}