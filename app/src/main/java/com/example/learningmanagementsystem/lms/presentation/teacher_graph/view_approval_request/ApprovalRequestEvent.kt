package com.example.learningmanagementsystem.lms.presentation.teacher_graph.view_approval_request

sealed interface ApprovalRequestEvent {
    data class Submit(val enrollmentId: Int): ApprovalRequestEvent
    data object Retry: ApprovalRequestEvent
}