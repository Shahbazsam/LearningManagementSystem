package com.example.learningmanagementsystem.lms.data.dtos.chat

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.time.LocalDateTime


@Serializable
data class ChatRoomDto(
    val id: Int,
    val name: String,
    val courseId: Int,
    val courseName: String,
    @Contextual
    val createdAt: LocalDateTime,
    val memberCount: Int,
    val lastMessage: LastMessage,
    val unreadCount: Int
)


@Serializable
data class LastMessage(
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