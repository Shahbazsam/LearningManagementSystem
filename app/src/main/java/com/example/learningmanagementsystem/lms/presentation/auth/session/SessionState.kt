package com.example.learningmanagementsystem.lms.presentation.auth.session

data class SessionState(
    val isLoggedIn: Boolean? = null,
    val canTeach: Boolean? = null,
    val canStudy: Boolean? = null,
    val role: Int? = null
)
