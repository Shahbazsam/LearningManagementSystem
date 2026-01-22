package com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval

import com.example.learningmanagementsystem.lms.data.dtos.admin.PendingCourseResponseDto
import com.example.learningmanagementsystem.lms.domain.model.admin.PendingCourseResponseModel

data class PendingApprovalScreenState(
    val pendingList: List<PendingCourseResponseModel> = emptyList(),
    val isLoading: Boolean = true,
    val isError: Boolean  = false,
)