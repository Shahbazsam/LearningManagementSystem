package com.example.learningmanagementsystem.lms.presentation.student_graph.test

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttemptTestScreenRoot(
    attemptId: Long,
    viewModel: AttemptTestViewModel,
    onBack: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(attemptId) {
        viewModel.onEvent(AttemptEvent.SetAttempt(attemptId))
    }

    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { e ->
            when (e) {
                is AttemptUiEvent.ShowMessage -> snackbarHostState.showSnackbar(e.message)
                is AttemptUiEvent.Finished -> snackbarHostState.showSnackbar("Score: ${e.score}/${e.total}")
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(state.title.ifBlank { "Attempt Test" }) },
                navigationIcon = { IconButton(onClick = onBack) { Text("←") } }
            )
        }
    ) { padding ->
        AttemptTestScreen(
            modifier = Modifier.padding(padding),
            state = state,
            onEvent = viewModel::onEvent
        )
    }
}

@Composable
fun AttemptTestScreen(
    state: AttemptState,
    onEvent: (AttemptEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(BackGround)
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (state.isLoading) {
            CircularProgressIndicator()
            return
        }

        // Timer + result
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Time left: ${formatTime(state.remainingSeconds)}", color = TextSecondary)
            if (state.score != null && state.total != null) {
                Text("Score: ${state.score}/${state.total}", style = MaterialTheme.typography.titleMedium)
            }
        }

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(state.questions, key = { it.id }) { q ->
                val opts = state.optionsByQuestionId[q.id].orEmpty()
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(q.text, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))

                        val selected = state.selectedByQuestionId[q.id]
                        opts.forEach { opt ->
                            val idx = opt.position
                            Row(Modifier.fillMaxWidth()) {
                                RadioButton(
                                    selected = selected == idx,
                                    onClick = { onEvent(AttemptEvent.SelectOption(q.id, idx)) },
                                    enabled = !state.isLocked
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(opt.text)
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { onEvent(AttemptEvent.SubmitClicked) },
            enabled = !state.isLocked,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.isLocked) "Submitted" else "Submit")
        }
    }
}

private fun formatTime(seconds: Long): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%02d:%02d".format(m, s)
}
