package com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval_detail

sealed interface PendingApprovalDetailEvent {
    data class CourseIdChanged(val id : Int) : PendingApprovalDetailEvent
    data class RejectionReasonChanged(val reason: String) : PendingApprovalDetailEvent
    data class IsApprovedChanged(val isApprovedOrNot: Boolean) : PendingApprovalDetailEvent
    data object Submit : PendingApprovalDetailEvent

}