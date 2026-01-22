package com.example.learningmanagementsystem.lms.presentation.chat.chat_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.lms.domain.model.chat.SendChatMessageModel
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatScreenViewModel(
    private val lmsUseCases: LMSUseCases
): ViewModel() {

    private val _state = MutableStateFlow(ChatScreenUiState())
    val state =_state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    fun onEvent(event: ChatScreenEvent){
        when(event){
            is ChatScreenEvent.OnChatRoomIdChanged -> {
                _state.update {
                    it.copy(
                        chatRoomId = event.id
                    )
                }
                getMessages()
            }
            is ChatScreenEvent.OnMessageChanged -> {
                _state.update {
                    it.copy(
                        messageText = event.text
                    )
                }
            }
            ChatScreenEvent.SendMessage -> sendMessage()
            ChatScreenEvent.GetMessages -> getMessages()
            ChatScreenEvent.Retry -> {
                _state.update {
                    it.copy(
                        initialLoading = true
                    )
                }
                getMessages()
            }
        }
    }

    private fun getMessages(){
        viewModelScope.launch {
            _state.value.chatRoomId?.let { id ->
                lmsUseCases.getChatUseCase
                    .invoke(id)
                    .onSuccess { result ->
                        _state.update {
                            it.copy(
                                initialLoading = false,
                                messages = result
                            )
                        }
                    }
                    .onError {
                        _state.update {
                            it.copy(
                                initialLoading = false,
                                isError = true
                            )
                        }
                    }
            }
        }
    }
    private fun sendMessage(){
        viewModelScope.launch {
            val currentState = _state.value
            if(!currentState.messageText.isNotBlank()) {
                _responseEvents.emit(SuccessAndErrorEvents.Error("Message Can't be blank"))
                return@launch
            }
            currentState.chatRoomId?.let { id ->
                val messageToSend = SendChatMessageModel(
                    chatRoomId = id,
                    content = currentState.messageText,
                    replyToMessageId = null
                )
                _state.update {
                    it.copy(
                        isSendingMessageLoading = true
                    )
                }
                lmsUseCases.sendChatUseCase
                    .invoke(sendChatMessageModel = messageToSend)
                    .onSuccess {
                        _state.update {
                            it.copy(
                                isSendingMessageLoading = false
                            )
                        }
                    }
                    .onError {
                        _responseEvents.emit(SuccessAndErrorEvents.Error("Couldn't send Message, Try Again!"))
                        _state.update {
                            it.copy(
                                isSendingMessageLoading = false
                            )
                        }
                    }
            }
        }
    }
}