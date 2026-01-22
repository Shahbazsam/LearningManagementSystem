package com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen

import android.content.ActivityNotFoundException
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import getButtonText
import getMaterialIcon
import getMaterialIntent
import getMaterialTypeName

@Composable
fun MaterialDetailScreenRoot(
    viewModel: MaterialDetailScreenViewModel
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.responseEvents.collect { event ->
            when (event) {
                is SuccessAndErrorEvents.Error -> {
                    makeToast(context, event.message)
                }

                is SuccessAndErrorEvents.Success -> {
                    makeToast(context, "marked as read")
                }
            }
        }
    }

    MaterialDetailScreen(
        isLoading = state.isLoading,
        material = state.material,
        onEvent = { event ->
            viewModel.onEvent(event)
        }
    )

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialDetailScreen(
    isLoading: Boolean,
    material: GetMaterialsRequestModel?,
    onEvent: (MaterialDetailScreenEvent) -> Unit
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    if (material == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("No material selected")
        }
        return
    }

    val canOpen = material.fileUrl != null || material.hasFileData
    val markEnabled = material.isRead != true // false OR null => enabled

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround)
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            androidx.compose.material3.Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (material.type == 5 && !material.fileUrl.isNullOrBlank()) {
                        AsyncImage(
                            model = material.fileUrl,
                            contentDescription = material.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(190.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            androidx.compose.material3.Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.size(52.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = material.getMaterialIcon(),
                                        contentDescription = material.getMaterialTypeName()
                                    )
                                }
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = material.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = material.getMaterialTypeName(),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            // Read status chip
                            androidx.compose.material3.AssistChip(
                                onClick = {},
                                enabled = false,
                                label = {
                                    Text(if (material.isRead == true) "Read" else "Unread")
                                }
                            )
                        }
                    }
                }
            }

            // Description Card
            androidx.compose.material3.Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "Description",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = material.description?.takeIf { it.isNotBlank() } ?: "No description provided.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            // Info / metadata
            androidx.compose.material3.Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        "Details",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    InfoRow(label = "Course", value = material.courseName)
                    InfoRow(label = "Uploaded by", value = material.uploadedBy)
                    InfoRow(label = "Uploaded at", value = material.uploadedAt)

                    material.topic?.takeIf { it.isNotBlank() }?.let {
                        InfoRow(label = "Topic", value = it)
                    }

                    // file meta (only if present)
                    val meta = buildString {
                        material.fileName?.let { append(it) }
                        material.contentType?.let { if (isNotEmpty()) append(" • "); append(it) }
                        material.fileSize?.let { if (isNotEmpty()) append(" • "); append("${it} KB") }
                    }
                    if (meta.isNotBlank()) {
                        InfoRow(label = "File", value = meta)
                    }
                }
            }

            // Open / action card (if non-image)
            if (material.type != 5) {
                androidx.compose.material3.Card(
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            "Actions",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )

                        androidx.compose.material3.Button(
                            onClick = {
                                val url = material.fileUrl
                                if (url != null) {
                                    val intent = getMaterialIntent(url, material.type)
                                    try {
                                        context.startActivity(intent)
                                    } catch (_: ActivityNotFoundException) {
                                        Toast.makeText(context, "No app found to open this file", Toast.LENGTH_SHORT).show()
                                    }
                                } else {
                                    Toast.makeText(context, "No file link available", Toast.LENGTH_SHORT).show()
                                }
                            },
                            enabled = canOpen,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(material.getButtonText())
                        }
                    }
                }
            }

            Spacer(Modifier.height(4.dp))
        }

        // Bottom CTA (consistent, full-width)
        androidx.compose.material3.Surface(
            tonalElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                androidx.compose.material3.Button(
                    onClick = { onEvent(MaterialDetailScreenEvent.MarkAsRead(material.id)) },
                    enabled = markEnabled && !isLoading,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp
                        )
                        Spacer(Modifier.size(10.dp))
                        Text("Marking…")
                    } else {
                        Text(if (material.isRead == true) "Already read" else "Mark as read")
                    }
                }

                // Optional secondary hint
                if (material.isRead == true) {
                    Text(
                        "This material is already marked as read.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium
        )
    }
}
