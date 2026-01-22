package com.example.learningmanagementsystem.lms.data.repository

import com.example.learningmanagementsystem.core.data.safeCall
import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.chat.ChatMessage
import com.example.learningmanagementsystem.lms.data.dtos.chat.ChatMessagesResponse
import com.example.learningmanagementsystem.lms.data.dtos.chat.ChatRoomDto
import com.example.learningmanagementsystem.lms.data.dtos.chat.SendChatMessage
import com.example.learningmanagementsystem.lms.domain.repository.ChatRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ChatRepositoryImpl(
    private val httpClient: HttpClient
): ChatRepository {
    override suspend fun getMyChatRooms(): Result<List<ChatRoomDto>, DataError.Remote> {
        return safeCall<List<ChatRoomDto>> {
            httpClient.get(
                urlString = "/api/chats/my-chats"
            )
        }
    }
    override suspend fun getMessages(chatRoomId: Int): Result<List<ChatMessage>, DataError.Remote> {

        val allMessages = mutableListOf<ChatMessage>()
        var currentPage = 1
        val pageSize = 200

        while (true){
            val result = safeCall<ChatMessagesResponse> {
                httpClient.get(
                    urlString = "/api/Chats/$chatRoomId/messages"
                ) {
                    parameter("page", currentPage)
                    parameter("pageSize", pageSize)
                }
            }
            when(result){
                is Result.Error -> {
                    return Result.Error(result.error)
                }
                is Result.Success -> {
                    allMessages.addAll(result.data.messages)
                    if (!result.data.hasMore) break

                    currentPage++
                }
            }
        }
        return Result.Success(allMessages)
    }

    override suspend fun sendMessage(sendChatMessage: SendChatMessage): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            httpClient.post(
                urlString = "/api/Chats/messages"
            ) {
                contentType(ContentType.Application.Json)
                setBody(sendChatMessage)
            }
        }
    }
}