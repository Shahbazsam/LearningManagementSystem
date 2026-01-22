package com.example.learningmanagementsystem.lms.presentation.chat.chat_room.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.learningmanagementsystem.lms.domain.model.chat.ChatRoomModel
import com.example.learningmanagementsystem.lms.domain.model.chat.LastMessageModel
import com.example.learningmanagementsystem.ui.theme.SecondaryBlueLight
import com.example.learningmanagementsystem.ui.theme.TextPrimary
import com.example.learningmanagementsystem.ui.theme.TextSecondary
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun ChatRoomCard(
    chatRoom: ChatRoomModel,
    onChatRoomClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val last = chatRoom.lastMessage
    Card(
        modifier = modifier
            .clickable { onChatRoomClick(chatRoom.id) }
            .width(220.dp)
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SecondaryBlueLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = chatRoom.name,
                color = TextPrimary,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${chatRoom.courseName} • ${chatRoom.memberCount} members",
                color = TextSecondary,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = buildLastMessagePreview(last),
                color = TextSecondary,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = formatChatTime(last.createdAt),
                    color = TextSecondary,
                    style = MaterialTheme.typography.labelSmall
                )

                Spacer(Modifier.weight(1f))

                if (chatRoom.unreadCount > 0) {
                    UnreadBadge(count = chatRoom.unreadCount)
                }
            }
        }
    }
}

private fun buildLastMessagePreview(last: LastMessageModel): String {
    val senderPrefix = if (last.isOwnMessage) "You" else last.senderName

    val content = when {
        last.isDeleted -> "Message deleted"
        last.content.isBlank() -> "—"
        else -> last.content
    }

    return "$senderPrefix: $content"
}

@Composable
private fun UnreadBadge(count: Int) {
    val text = if (count > 99) "99+" else count.toString()

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(TextPrimary)
            .padding(horizontal = 8.dp, vertical = 3.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = SecondaryBlueLight,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}


private fun formatChatTime(time: LocalDateTime): String {
    val formatter = DateTimeFormatter.ofPattern("HH:mm")
    return time.format(formatter)
}