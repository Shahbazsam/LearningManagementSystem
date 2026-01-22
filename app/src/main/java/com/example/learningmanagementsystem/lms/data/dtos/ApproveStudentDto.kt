package com.example.learningmanagementsystem.lms.data.dtos

import kotlinx.serialization.Serializable


@Serializable
data class ApproveStudentDto(
    val enrollmentId: Int,
    val approve: Boolean
)
