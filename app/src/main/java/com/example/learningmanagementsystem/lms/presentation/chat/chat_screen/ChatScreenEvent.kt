package com.example.learningmanagementsystem.lms.presentation.chat.chat_screen

sealed interface ChatScreenEvent {
    data class OnChatRoomIdChanged(val id : Int): ChatScreenEvent
    data class OnMessageChanged(val text  : String) : ChatScreenEvent

    object SendMessage: ChatScreenEvent
    object GetMessages: ChatScreenEvent
    object Retry: ChatScreenEvent
}