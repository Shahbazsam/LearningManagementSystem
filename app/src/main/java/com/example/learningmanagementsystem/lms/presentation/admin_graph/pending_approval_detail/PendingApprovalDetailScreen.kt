package com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval_detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.lms.domain.model.admin.PendingCourseResponseModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.ui.components.ErrorScreen
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.TextPrimary
import com.example.learningmanagementsystem.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel

@Composable
fun PendingApprovalDetailScreenRoot(
    pendingCourse: PendingCourseResponseModel,
    onBack: () -> Unit,
    viewModel: PendingApprovalDetailViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(pendingCourse.id) {
        viewModel.onEvent(PendingApprovalDetailEvent.CourseIdChanged(pendingCourse.id))
    }

    LaunchedEffect(Unit) {
        viewModel.responseEvents.collect { event ->
            when (event) {
                is SuccessAndErrorEvents.Error -> makeToast(context, event.message)
                is SuccessAndErrorEvents.Success -> {
                    makeToast(context, event.message)
                    onBack()
                }
            }
        }
    }

    PendingApprovalDetailScreen(
        pendingCourse = pendingCourse,
        state = state,
        onEvent = viewModel::onEvent,
        onBack = onBack
    )
}

@Composable
fun PendingApprovalDetailScreen(
    pendingCourse: PendingCourseResponseModel,
    state: PendingApprovalDetailState,
    onEvent: (PendingApprovalDetailEvent) -> Unit,
    onBack: () -> Unit
) {
    val statusText = when (pendingCourse.status) {
        1 -> "Approved"
        2 -> "Rejected"
        else -> "Pending"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround)
    ) {
        // Top bar (simple + consistent)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = onBack,
                enabled = !state.isLoading
            ) { Text("Back") }

            Spacer(Modifier.weight(1f))

            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Request Detail",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )

            // Main info card (MaterialCard style)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = pendingCourse.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        AssistChip(
                            onClick = {},
                            enabled = false,
                            label = { Text(statusText) }
                        )
                    }

                    Text(
                        text = pendingCourse.description.ifBlank { "No description" },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "By ${pendingCourse.teacherName}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.weight(1f))
                        Text(
                            text = pendingCourse.createdAt,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    pendingCourse.rejectionReason?.takeIf { it.isNotBlank() }?.let { reason ->
                        Text(
                            text = "Reason: $reason",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Text(
                text = "Decision",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )

            // Decision card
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
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = state.isApproved == true,
                            onClick = { onEvent(PendingApprovalDetailEvent.IsApprovedChanged(true)) },
                            enabled = !state.isLoading
                        )
                        Text(
                            text = "Approve",
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = state.isApproved == false,
                            onClick = { onEvent(PendingApprovalDetailEvent.IsApprovedChanged(false)) },
                            enabled = !state.isLoading
                        )
                        Text(
                            text = "Reject",
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    if (state.isApproved == false) {
                        OutlinedTextField(
                            value = state.rejectionReason,
                            onValueChange = { onEvent(PendingApprovalDetailEvent.RejectionReasonChanged(it)) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 120.dp),
                            label = { Text("Rejection reason") },
                            enabled = !state.isLoading
                        )
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            // Submit button (full-width, bottom)
            Button(
                onClick = { onEvent(PendingApprovalDetailEvent.Submit) },
                enabled = !state.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Submit")
            }
        }
    }
}

