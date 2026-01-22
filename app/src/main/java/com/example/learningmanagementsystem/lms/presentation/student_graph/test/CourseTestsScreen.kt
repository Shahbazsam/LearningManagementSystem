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
fun CourseTestsScreenRoot(
    courseId: Long,
    viewModel: CourseTestsViewModel,
    onBack: () -> Unit,
    onAttempt: (Long) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(courseId) {
        viewModel.onEvent(CourseTestsEvent.SetCourse(courseId))
    }

    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { e ->
            when (e) {
                is CourseTestsUiEvent.NavigateToAttempt -> onAttempt(e.attemptId)
                is CourseTestsUiEvent.ShowMessage -> snackbarHostState.showSnackbar(e.message)
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Tests") },
                navigationIcon = { IconButton(onClick = onBack) { Text("←") } }
            )
        }
    ) { padding ->
        CourseTestsScreen(
            modifier = Modifier.padding(padding),
            state = state,
            onEvent = viewModel::onEvent
        )
    }
}

@Composable
fun CourseTestsScreen(
    state: CourseTestsState,
    onEvent: (CourseTestsEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(BackGround)
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (state.tests.isEmpty()) {
            Text("No tests for this course yet.", color = TextSecondary)
            return
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(state.tests) { test ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(test.title, style = MaterialTheme.typography.titleMedium)
                        if (test.description.isNotBlank()) {
                            Spacer(Modifier.height(4.dp))
                            Text(test.description, color = TextSecondary, style = MaterialTheme.typography.bodySmall)
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("Duration: ${test.durationMinutes} min", color = TextSecondary)

                        Spacer(Modifier.height(10.dp))
                        Button(
                            onClick = { onEvent(CourseTestsEvent.StartTestClicked(test.id)) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Start")
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        // Past scores (simple inline)
        if (state.history.isNotEmpty()) {
            Text("Past Attempts", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            state.history.take(5).forEach { a ->
                val scoreText = if (a.score != null && a.total != null) "${a.score}/${a.total}" else "-"
                Text("TestId ${a.testId} • $scoreText • ${a.status}", color = TextSecondary)
            }
        }
    }
}
