package com.example.learningmanagementsystem.lms.presentation.chat.chat_room

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatRoomViewModel(
    private val lmsUseCases: LMSUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(ChatRoomUiState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    init {
        getMyChatRooms()
    }

    fun onEvent(event: ChatRoomEvent) {
        when (event) {
            ChatRoomEvent.Retry -> getMyChatRooms()
        }
    }

    private fun getMyChatRooms() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    isError = false
                )
            }
            lmsUseCases.getMyChatRooms
                .invoke()
                .onSuccess { data ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            chatRooms = data
                        )
                    }
                }
                .onError {
                    _responseEvents.emit(SuccessAndErrorEvents.Error("Couldn't load chat Rooms, Try Again"))
                    _state.update {
                        it.copy(
                            isLoading = false,
                            isError = true
                        )
                    }
                }
        }
    }
}