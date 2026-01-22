package com.example.learningmanagementsystem.lms.data.dtos

import kotlinx.serialization.Serializable


@Serializable
data class RegisterAndLoginResponseDto(
    val userId : Int,
    val firstName : String,
    val lastName : String,
    val email : String,
    val role : Int,
    val canTeach: Boolean,
    val canStudy: Boolean,
    val groupClass : String?,
    val token : String
)
