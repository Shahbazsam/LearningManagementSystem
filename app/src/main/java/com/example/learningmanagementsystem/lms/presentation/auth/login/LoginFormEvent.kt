package com.example.learningmanagementsystem.lms.presentation.auth.login

sealed interface LoginFormEvent {
    data class EmailChanged(val email: String): LoginFormEvent
    data class PasswordChanged(val password: String): LoginFormEvent

    object Submit: LoginFormEvent
}