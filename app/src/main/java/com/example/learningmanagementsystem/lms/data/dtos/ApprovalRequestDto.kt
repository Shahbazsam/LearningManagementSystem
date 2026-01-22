package com.example.learningmanagementsystem.lms.data.dtos

import kotlinx.serialization.Serializable


@Serializable
data class ApprovalRequestDto(
    val id: Int,
    val studentId: Int,
    val studentName: String,
    val studentEmail: String,
    val groupClass: String,
    val courseId: Int,
    val courseTitle: String,
    val status: Int,
    val requestedAt: String,
)
