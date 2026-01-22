package com.example.learningmanagementsystem.lms.presentation.teacher_graph.view_approval_request

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.view_approval_request.components.ApprovalRequestCard
import com.example.learningmanagementsystem.ui.components.ErrorScreen
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import org.koin.androidx.compose.koinViewModel

@Composable
fun ApprovalRequestScreenRoot(
    viewModel: ApprovalRequestViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.responseEvents.collect { event ->
            when(event){
                is SuccessAndErrorEvents.Error -> {
                    makeToast(context , event.message)
                }
                is SuccessAndErrorEvents.Success -> {
                    makeToast(context , event.message)
                }
            }
        }
    }

    when(state.isError){
        true -> ErrorScreen {
            viewModel.onEvent(ApprovalRequestEvent.Retry)
        }
        false -> ApprovalRequestScreen(
           state = state,
            onEvent = { event ->
                viewModel.onEvent(event)
            }
        )
    }
}

@Composable
fun ApprovalRequestScreen(
    state: ApprovalRequestState,
    onEvent: (ApprovalRequestEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround)
    ) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(state.approvalRequests) { request ->
                ApprovalRequestCard(
                    approvalRequest = request,
                    isLoading = state.isApproving,
                    onApprove = onEvent
                )
            }
        }
    }
}
