package com.example.learningmanagementsystem.lms.domain.model

data class RegisterAndLoginResponseModel(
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
