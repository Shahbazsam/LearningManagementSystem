package com.example.learningmanagementsystem.lms.domain.model

data class ApprovalRequestModel(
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
