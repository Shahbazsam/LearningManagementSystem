package com.example.learningmanagementsystem.lms.data.dtos

import kotlinx.serialization.Serializable


@Serializable
data class RegisterRequestDto(
    val firstName : String,
    val lastName : String,
    val email  : String,
    val password : String,
    val role : Int,
    val canTeach: Boolean,
    val canStudy: Boolean,
    val groupClass : String?
)

enum class UserRole(val value : Int){
    Student(0),
    Teacher(1),
    Admin(2)
}
