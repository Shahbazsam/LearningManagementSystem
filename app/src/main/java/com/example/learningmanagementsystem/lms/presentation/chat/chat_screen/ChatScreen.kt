package com.example.learningmanagementsystem.lms.presentation.chat.chat_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.lms.presentation.chat.chat_screen.ChatScreenEvent
import com.example.learningmanagementsystem.lms.presentation.chat.chat_screen.ChatScreenUiState
import com.example.learningmanagementsystem.lms.presentation.chat.chat_screen.ChatScreenViewModel
import com.example.learningmanagementsystem.lms.presentation.chat.chat_screen.component.ChatTextField
import com.example.learningmanagementsystem.lms.presentation.chat.chat_screen.component.MessageBubble
import com.example.learningmanagementsystem.lms.presentation.chat.chat_screen.component.NoMessagesYet
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.ui.components.ErrorScreen
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel

@Composable
fun ChatScreenRoot(
    chatRoomId: Int,
    viewModel: ChatScreenViewModel = koinViewModel()
) {
    viewModel.onEvent(ChatScreenEvent.OnChatRoomIdChanged(chatRoomId))
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(true) {
        while (true) {
            viewModel.onEvent(ChatScreenEvent.GetMessages)
            delay(20_000)
        }
    }
    LaunchedEffect(Unit) {
        viewModel.responseEvents.collect { event ->
            when (event) {
                is SuccessAndErrorEvents.Error -> makeToast(context, event.message)
                is SuccessAndErrorEvents.Success -> makeToast(context, event.message)
            }
        }
    }
    ChatScreen(
        state = state,
        onEvent = { event ->
            viewModel.onEvent(event)
        }
    )
}

@Composable
fun ChatScreen(
    state: ChatScreenUiState,
    onEvent: (ChatScreenEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround)
            .padding(horizontal = 16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(BackGround),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "ChatRoom ${state.chatRoomId}",
                fontWeight = FontWeight.SemiBold,
                color = Color.DarkGray,
                fontSize = 22.sp
            )
        }
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when {
                state.initialLoading -> {
                    item {

                    }
                }

                state.isError -> {
                    item {
                        ErrorScreen { onEvent(ChatScreenEvent.Retry) }
                    }
                }

                else -> {
                    if (state.messages.isEmpty())
                        item { NoMessagesYet() }
                    else
                        items(items = state.messages, key = { it.id }) { message ->
                            MessageBubble(message = message)
                        }
                }
            }
        }
        ChatTextField(
            value = state.messageText,
            onValueChange = { onEvent(ChatScreenEvent.OnMessageChanged(it)) },
            onSendClick = { onEvent(ChatScreenEvent.SendMessage) },
            isSending = state.isSendingMessageLoading
        )
    }
}

