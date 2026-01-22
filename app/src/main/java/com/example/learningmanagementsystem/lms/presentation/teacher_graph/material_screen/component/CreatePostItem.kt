package com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.component

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.TeacherMaterialScreenEvent
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.TeacherMaterialScreenState
import com.example.learningmanagementsystem.ui.components.CustomButton
import com.example.learningmanagementsystem.ui.components.CustomTextField
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.PrimaryBlue
import com.example.learningmanagementsystem.ui.theme.PrimaryBlueDark
import com.example.learningmanagementsystem.ui.theme.SecondaryBlueLight
import com.example.learningmanagementsystem.ui.theme.SecondaryBlueMedium
import com.example.learningmanagementsystem.ui.theme.TextPrimary
import com.example.learningmanagementsystem.ui.theme.TextSecondary

@Composable
fun CreatePostItem(
    state: TeacherMaterialScreenState,
    onEvent: (TeacherMaterialScreenEvent) -> Unit,
    onGetFile: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            CustomTextField(
                stateError = state.titleError,
                value = state.title,
                onValueChange = { onEvent(TeacherMaterialScreenEvent.OnTitleChanged(it)) },
                label = "Title",
                placeHolder = "Enter title"
            )

            CustomTextField(
                stateError = state.topicError,
                value = state.topic,
                onValueChange = { onEvent(TeacherMaterialScreenEvent.OnTopicChanged(it)) },
                label = "Topic",
                placeHolder = "Enter topic"
            )

            CustomTextField(
                stateError = null,
                value = state.attachmentUrl ?: "",
                onValueChange = { onEvent(TeacherMaterialScreenEvent.OnAttachmentUrlChanged(it)) },
                label = "URL",
                placeHolder = "Enter URL"
            )

            CustomTextField(
                modifier = Modifier.height(122.dp),
                stateError = state.descriptionError,
                value = state.description,
                onValueChange = { onEvent(TeacherMaterialScreenEvent.OnDescriptionChanged(it)) },
                label = "Description",
                placeHolder = "Enter description"
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalIconButton(
                    onClick = onGetFile,
                    shape = RoundedCornerShape(14.dp),
                    colors = IconButtonDefaults.filledTonalIconButtonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Attach file")
                }

                Spacer(Modifier.width(12.dp))

                Text(
                    text = if (state.file != null) "File attached" else "No file",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )

                Button(
                    onClick = { onEvent(TeacherMaterialScreenEvent.OnCreatePost) },
                    enabled = !state.isLoadingCreatingPost,
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp)
                ) {
                    if (state.isLoadingCreatingPost) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp
                        )
                        Spacer(Modifier.width(10.dp))
                        Text("Creating…")
                    } else {
                        Text("Create")
                    }
                }
            }
        }
    }
}





@Preview(showBackground = true)
@Composable
fun PrevPost2() {
    val file: Uri = Uri.parse("me")
    CreatePostItem(
        state = TeacherMaterialScreenState(file = file),
        onEvent = {},
        onGetFile = {}
    )
}


