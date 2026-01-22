package com.example.learningmanagementsystem.lms.domain.model.admin

import kotlinx.serialization.Serializable


@Serializable
data class PendingCourseResponseModel(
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
