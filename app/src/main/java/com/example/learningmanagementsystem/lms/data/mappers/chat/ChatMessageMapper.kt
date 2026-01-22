package com.example.learningmanagementsystem.lms.data.mappers.chat

import com.example.learningmanagementsystem.lms.data.dtos.chat.ChatMessage
import com.example.learningmanagementsystem.lms.domain.model.chat.ChatMessageModel


fun ChatMessage.toModel() : ChatMessageModel{
    return ChatMessageModel(
        id = id,
        content = content,
        senderId = senderId,
        senderName = senderName,
        senderInitials = senderInitials,
        isTeacher = isTeacher,
        createdAt = createdAt,
        isEdited = isEdited,
        isDeleted = isDeleted,
        replyToMessageId = replyToMessageId,
        replyToMessage = replyToMessage,
        isOwnMessage = isOwnMessage
    )
}