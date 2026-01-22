package com.example.learningmanagementsystem.lms.domain.model

data class CourseResponseModel(
    val id: Int,
    val title: String,
    val description: String,
    val invitationCode: String,
    val teacherName: String,
    val teacherId: Int,
    val createdAt: String
)
