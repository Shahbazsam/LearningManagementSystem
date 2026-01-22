package com.example.learningmanagementsystem.lms.domain.model.admin

data class ApproveOrRejectCourseModel(
    val courseId: Int,
    val approve: Boolean,
    val rejectReason: String
)
