package com.example.learningmanagementsystem.lms.domain.repository

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.chat.ChatMessage
import com.example.learningmanagementsystem.lms.data.dtos.chat.ChatRoomDto
import com.example.learningmanagementsystem.lms.data.dtos.chat.SendChatMessage

interface ChatRepository {
    suspend fun getMyChatRooms(): Result<List<ChatRoomDto>, DataError.Remote>
    suspend fun getMessages(chatRoomId: Int): Result<List<ChatMessage> , DataError.Remote>
    suspend fun sendMessage(sendChatMessage: SendChatMessage): Result<Unit, DataError.Remote >
}