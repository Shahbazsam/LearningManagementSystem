package com.example.learningmanagementsystem.lms.domain.use_case.chat

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.mappers.chat.toModel
import com.example.learningmanagementsystem.lms.domain.model.chat.ChatMessageModel
import com.example.learningmanagementsystem.lms.domain.repository.ChatRepository

class GetChatUseCase(
    private val chatRepository: ChatRepository
) {
    suspend operator fun invoke(id: Int): Result<List<ChatMessageModel>, DataError.Remote> {
        return chatRepository
            .getMessages(id)
            .map { list ->
                list.map { message ->
                    message.toModel()
                }
            }
    }
}