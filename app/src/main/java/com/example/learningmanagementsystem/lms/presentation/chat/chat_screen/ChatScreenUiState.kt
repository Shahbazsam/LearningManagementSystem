package com.example.learningmanagementsystem.lms.presentation.chat.chat_screen

import com.example.learningmanagementsystem.lms.domain.model.chat.ChatMessageModel

data class ChatScreenUiState(
    val initialLoading: Boolean = true,
    val chatRoomId: Int? = null,
    val messages: List<ChatMessageModel> = emptyList(),
    val isError: Boolean = false,

    val messageText: String = "",
    val isSendingMessageLoading: Boolean = false,
)