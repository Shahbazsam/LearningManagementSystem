package com.example.learningmanagementsystem.lms.domain.model.chat

import java.time.LocalDateTime

data class ChatRoomModel(
    val id: Int,
    val name: String,
    val courseId : Int,
    val courseName : String,
    val createdAt: LocalDateTime,
    val memberCount: Int,
    val lastMessage : LastMessageModel,
    val unreadCount: Int
)


data class LastMessageModel(
    val id: Int,
    val content: String,
    val senderId : Int,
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


