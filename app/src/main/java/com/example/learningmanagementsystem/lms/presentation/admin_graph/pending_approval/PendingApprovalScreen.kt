package com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.lms.domain.model.admin.PendingCourseResponseModel
import com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval.components.PendingRequestCard
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.ui.components.ErrorScreen
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import org.koin.androidx.compose.koinViewModel


@Composable
fun PendingApprovalScreenRoot(
    viewModel: PendingApprovalScreenViewModel = koinViewModel(),
    onRequestClick: (PendingCourseResponseModel) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(true) {
        viewModel.responseEvents.collect { event ->
            when (event) {
                is SuccessAndErrorEvents.Error -> {
                    makeToast(context, event.message)
                }

                is SuccessAndErrorEvents.Success -> {
                    makeToast(context, event.message)
                }
            }
        }
    }

    when {
        state.isLoading -> {}
        state.isError -> {
            ErrorScreen {
                viewModel.onEvent(PendingApprovalScreenEvents.Retry)
            }
        }

        else -> {
            PendingApprovalScreen(
                pendingRequest = state.pendingList,
                onRequestClick = onRequestClick
            )
        }
    }
}


@Composable
fun PendingApprovalScreen(
    pendingRequest: List<PendingCourseResponseModel>,
    onRequestClick: (PendingCourseResponseModel) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround)
    ) {
        Text(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            text = "Requests",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items = pendingRequest, key = { it.id }) { request ->
                PendingRequestCard(
                    request = request,
                    onRequestClick = onRequestClick
                )
            }
        }
    }
}