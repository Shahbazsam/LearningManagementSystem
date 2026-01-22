package com.example.learningmanagementsystem.lms.presentation.teacher_graph.view_approval_request

import com.example.learningmanagementsystem.lms.domain.model.ApprovalRequestModel

data class ApprovalRequestState(
    val approvalRequests: List<ApprovalRequestModel> = emptyList(),
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val enrollmentId: Int? = null,

    val isApproving: Boolean = false
)
