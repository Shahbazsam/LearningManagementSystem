package com.example.learningmanagementsystem.lms.data.dtos.chat

import kotlinx.serialization.Serializable


@Serializable
data class SendChatMessage(
    val chatRoomId: Int,
    val content: String,
    val replyToMessageId: Int?
)
