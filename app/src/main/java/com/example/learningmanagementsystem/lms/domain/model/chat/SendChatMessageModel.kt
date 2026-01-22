package com.example.learningmanagementsystem.lms.domain.model.chat



data class SendChatMessageModel(
    val chatRoomId: Int,
    val content: String,
    val replyToMessageId: Int?
)
