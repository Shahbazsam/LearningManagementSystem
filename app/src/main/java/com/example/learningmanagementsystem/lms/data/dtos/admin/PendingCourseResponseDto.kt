package com.example.learningmanagementsystem.lms.data.dtos.admin

import kotlinx.serialization.Serializable


@Serializable
data class PendingCourseResponseDto(
    val id : Int,
    val title: String,
    val description: String,
    val invitationCode: String,
    val teacherName: String,
    val teacherId: Int,
    val status: Int,
    val rejectionReason: String?,
    val createdAt: String,
    val approvedAt: String?
)
