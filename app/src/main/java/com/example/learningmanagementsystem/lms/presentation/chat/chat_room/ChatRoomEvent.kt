package com.example.learningmanagementsystem.lms.presentation.chat.chat_room

sealed interface ChatRoomEvent {
    object Retry : ChatRoomEvent
}