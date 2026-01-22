package com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval_detail

import com.example.learningmanagementsystem.lms.domain.model.admin.PendingCourseResponseModel

data class PendingApprovalDetailState(
    val courseId: Int? = null,
    val isLoading: Boolean = false,
    val rejectionReason: String = "",
    val isApproved: Boolean?= null
)
