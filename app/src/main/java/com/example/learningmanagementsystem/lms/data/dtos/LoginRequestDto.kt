package com.example.learningmanagementsystem.lms.data.dtos

import kotlinx.serialization.Serializable


@Serializable
data class LoginRequestDto(
    val email: String,
    val password : String
)