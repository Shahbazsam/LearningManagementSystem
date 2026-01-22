package com.example.learningmanagementsystem.lms.domain.model

import com.example.learningmanagementsystem.lms.data.dtos.UserRole

data class RegisterRequestModel(
    val firstName : String,
    val lastName : String,
    val email  : String,
    val password : String,
    val role : UserRole,
    val canTeach: Boolean,
    val canStudy: Boolean,
    val groupClass : String?
)

