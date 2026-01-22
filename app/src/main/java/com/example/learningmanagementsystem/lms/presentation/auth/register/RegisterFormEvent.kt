package com.example.learningmanagementsystem.lms.presentation.auth.register

import com.example.learningmanagementsystem.lms.data.dtos.UserRole

sealed interface RegisterFormEvent {
    data class FirstNameChanged(val firstName: String) : RegisterFormEvent
    data class LastNameChanged(val lastName: String ) : RegisterFormEvent
    data class EmailChanged(val email: String) : RegisterFormEvent
    data class PasswordChanged(val password: String): RegisterFormEvent
    data class RepeatedPasswordChanged(val repeatedPassword: String): RegisterFormEvent
    data class RoleChanged(val role: UserRole): RegisterFormEvent
    data class GroupClassChanged(val groupClass: String): RegisterFormEvent
    data class CanStudyChanged(val canStudy: Boolean): RegisterFormEvent
    data class CanTeachChanged(val canTeach: Boolean): RegisterFormEvent

    object Submit: RegisterFormEvent
}