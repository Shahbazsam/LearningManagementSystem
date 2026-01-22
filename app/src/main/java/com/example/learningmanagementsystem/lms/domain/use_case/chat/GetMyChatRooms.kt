package com.example.learningmanagementsystem.lms.domain.use_case.chat

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.mappers.chat.toModel
import com.example.learningmanagementsystem.lms.domain.model.chat.ChatRoomModel
import com.example.learningmanagementsystem.lms.domain.repository.ChatRepository

class GetMyChatRooms(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(): Result<List<ChatRoomModel>, DataError.Remote> {
        return repository.getMyChatRooms().map { chatRooms ->
                chatRooms.map { chatRoom ->
                    chatRoom.toModel()
                }
            }
    }
}