package com.example.learningmanagementsystem.lms.data.mappers.chat

import com.example.learningmanagementsystem.lms.data.dtos.chat.SendChatMessage
import com.example.learningmanagementsystem.lms.domain.model.chat.SendChatMessageModel


fun SendChatMessageModel.toDto(): SendChatMessage {
    return SendChatMessage(
        chatRoomId = chatRoomId,
        content = content,
        replyToMessageId = replyToMessageId
    )
}