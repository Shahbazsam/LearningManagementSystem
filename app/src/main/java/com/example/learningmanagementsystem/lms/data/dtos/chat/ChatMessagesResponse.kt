package com.example.learningmanagementsystem.lms.data.dtos.chat

import kotlinx.serialization.Serializable


@Serializable
data class ChatMessagesResponse(
    val messages: List<ChatMessage>,
    val hasMore: Boolean,
    val totalCount: Int
)
