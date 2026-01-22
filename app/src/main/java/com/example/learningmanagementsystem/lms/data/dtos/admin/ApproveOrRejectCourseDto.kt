package com.example.learningmanagementsystem.lms.data.dtos.admin

import kotlinx.serialization.Serializable

@Serializable
data class ApproveOrRejectCourseDto(
    val courseId: Int,
    val approve: Boolean,
    val rejectReason: String
)
