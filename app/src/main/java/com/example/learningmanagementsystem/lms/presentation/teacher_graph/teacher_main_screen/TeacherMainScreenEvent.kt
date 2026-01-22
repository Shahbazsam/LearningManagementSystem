package com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen

sealed interface TeacherMainScreenEvent {
    data class OnTitleChanged(val title: String): TeacherMainScreenEvent
    data class OnDescriptionChanges(val description: String): TeacherMainScreenEvent
    data object Submit: TeacherMainScreenEvent

    data object ShowDialog: TeacherMainScreenEvent
    data object HideDialog: TeacherMainScreenEvent
    data object Retry: TeacherMainScreenEvent
}