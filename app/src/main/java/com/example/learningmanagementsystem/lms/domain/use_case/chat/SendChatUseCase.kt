package com.example.learningmanagementsystem.lms.domain.use_case.chat

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.mappers.chat.toDto
import com.example.learningmanagementsystem.lms.domain.model.chat.SendChatMessageModel
import com.example.learningmanagementsystem.lms.domain.repository.ChatRepository

class SendChatUseCase(
    private val chatRepository: ChatRepository
) {
    suspend operator fun invoke(sendChatMessageModel: SendChatMessageModel): Result<Unit, DataError.Remote> {
        return chatRepository
            .sendMessage(
                sendChatMessage = sendChatMessageModel.toDto()
            )
    }
}