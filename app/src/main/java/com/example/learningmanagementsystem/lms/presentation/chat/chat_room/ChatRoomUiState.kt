package com.example.learningmanagementsystem.lms.presentation.chat.chat_room

import com.example.learningmanagementsystem.lms.domain.model.chat.ChatRoomModel

data class ChatRoomUiState(
    val isLoading: Boolean = true,
    val chatRooms: List<ChatRoomModel> = emptyList(),
    val isError: Boolean = false
)
