package com.example.learningmanagementsystem.lms.data.dtos.chat

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.time.LocalDateTime


@Serializable
data class ChatMessage(
    val id: Int,
    val content: String,
    val senderId: Int,
    val senderName: String,
    val senderInitials: String,
    val isTeacher: Boolean,
    @Contextual
    val createdAt: LocalDateTime,
    val isEdited: Boolean,
    val isDeleted: Boolean,
    val replyToMessageId: Int?,
    val replyToMessage: String?,
    val isOwnMessage: Boolean
)
