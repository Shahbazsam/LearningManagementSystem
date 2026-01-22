package com.example.learningmanagementsystem.lms.data.dtos

import kotlinx.serialization.Serializable


@Serializable
data class CourseResponseDto(
    val id: Int,
    val title: String,
    val description: String,
    val invitationCode: String,
    val teacherName: String,
    val teacherId: Int,
    val createdAt: String
)
