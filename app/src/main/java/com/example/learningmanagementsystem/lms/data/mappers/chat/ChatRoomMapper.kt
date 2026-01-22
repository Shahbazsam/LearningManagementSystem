package com.example.learningmanagementsystem.lms.data.mappers.chat

import com.example.learningmanagementsystem.lms.data.dtos.chat.ChatRoomDto
import com.example.learningmanagementsystem.lms.data.dtos.chat.LastMessage
import com.example.learningmanagementsystem.lms.domain.model.chat.ChatRoomModel
import com.example.learningmanagementsystem.lms.domain.model.chat.LastMessageModel


fun ChatRoomDto.toModel(): ChatRoomModel {
    return ChatRoomModel(
        id = id,
        name = name,
        courseId = courseId,
        courseName = courseName,
        createdAt = createdAt,
        memberCount = memberCount,
        lastMessage = lastMessage.toModel(),
        unreadCount = unreadCount
    )
}


fun LastMessage.toModel(): LastMessageModel {
    return LastMessageModel(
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