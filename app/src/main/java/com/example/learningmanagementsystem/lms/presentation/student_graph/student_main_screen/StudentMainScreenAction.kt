package com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen

sealed interface StudentMainScreenAction {
    data class OnInvitationCodeChange(val invitationCode : String): StudentMainScreenAction
    data object Submit: StudentMainScreenAction

    data object ShowDialog: StudentMainScreenAction
    data object HideDialog: StudentMainScreenAction
    data object Retry: StudentMainScreenAction
}