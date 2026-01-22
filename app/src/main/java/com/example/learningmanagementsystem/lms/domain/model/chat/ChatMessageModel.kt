package com.example.learningmanagementsystem.lms.domain.model.chat

import java.time.LocalDateTime

data class ChatMessageModel(
    val id: Int,
    val content: String,
    val senderId: Int,
    val senderName: String,
    val senderInitials: String,
    val isTeacher: Boolean,
    val createdAt: LocalDateTime,
    val isEdited: Boolean,
    val isDeleted: Boolean,
    val replyToMessageId: Int?,
    val replyToMessage: String?,
    val isOwnMessage: Boolean
)




