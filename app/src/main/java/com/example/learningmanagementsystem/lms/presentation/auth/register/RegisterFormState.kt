package com.example.learningmanagementsystem.lms.presentation.auth.register

import com.example.learningmanagementsystem.lms.data.dtos.UserRole

data class RegisterFormState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val emailError: String? = null,
    val password: String = "",
    val passwordError: String? = null,
    val repeatedPassword: String = "",
    val repeatedPasswordError: String? = null,
    val canStudy: Boolean? = null,
    val canStudyError: String? = null,
    val canTeach: Boolean? = null,
    val canTeachError: String? = null,
    val role: UserRole = UserRole.Student,
    val groupClass: String = "",

    val isLoading: Boolean = false,
)
