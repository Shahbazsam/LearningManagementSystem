package com.example.learningmanagementsystem.lms.presentation.chat.chat_room

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.lms.presentation.chat.chat_room.component.ChatRoomCard
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.ui.components.ErrorScreen
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel


@Composable
fun ChatRoomScreenRoot(
    onChatRoomClick: (Int) -> Unit,
    viewModel: ChatRoomViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.responseEvents.collect { events ->
            when(events){
                is SuccessAndErrorEvents.Error -> {
                    makeToast(context , events.message)
                }
                is SuccessAndErrorEvents.Success -> {
                    makeToast(context , events.message)
                }
            }

        }
    }
    when {
        state.isError -> {
            ErrorScreen { viewModel.onEvent(ChatRoomEvent.Retry) }
        }
        else -> {
            ChatRoomScreen(
                state = state,
                onChatRoomClick = onChatRoomClick
            )
        }
    }

}

@Composable
fun ChatRoomScreen(
    state: ChatRoomUiState,
    onChatRoomClick: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "ChatRooms",
            color = TextSecondary,
            style = MaterialTheme.typography.bodyMedium
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.chatRooms , key = {chatRoomData -> chatRoomData.id}) { chatRoomData ->
                ChatRoomCard(
                    chatRoom = chatRoomData,
                    onChatRoomClick = onChatRoomClick
                )
            }
        }
    }
}