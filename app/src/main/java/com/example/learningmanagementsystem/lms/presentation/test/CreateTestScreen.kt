package com.example.learningmanagementsystem.lms.presentation.test

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.ui.components.ErrorScreen
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel

/**
 * Root -> collects state, handles one-off events (toast/snackbar),
 * and passes state + onEvent to the pure UI composable.
 *
 * Note: You said "Hilt DI" earlier, but your sample uses Koin.
 * I'll keep this ROOT pattern the same; swap the ViewModel provider:
 * - Koin: koinViewModel()
 * - Hilt: hiltViewModel()
 */
// import org.koin.androidx.compose.koinViewModel
// import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTestScreenRoot(
    courseId: Long,
    viewModel: CreateTestViewModel =  koinViewModel() ,
    onBack: () -> Unit,
    onPublished: (Long) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(courseId) {
        viewModel.onEvent(CreateTestEvent.SetCourse(courseId))
    }


    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { e ->
            when (e) {
                is CreateTestUiEvent.ShowMessage -> snackbarHostState.showSnackbar(e.message)
                is CreateTestUiEvent.Published -> onPublished(e.testId)
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Create Test") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Text("←") }
                }
            )
        }
    ) { padding ->
        when (state.isError) {
            true -> ErrorScreen { viewModel.onEvent(CreateTestEvent.ClearError) }
            false -> CreateTestScreen(
                modifier = Modifier.padding(padding),
                state = state,
                onEvent = viewModel::onEvent
            )
        }
    }
}

@Composable
fun CreateTestScreen(
    state: CreateTestUiState,
    onEvent: (CreateTestEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(BackGround)
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Title
        OutlinedTextField(
            value = state.title,
            onValueChange = { onEvent(CreateTestEvent.TitleChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Test name") },
            singleLine = true
        )

        Spacer(Modifier.height(10.dp))

        // Description
        OutlinedTextField(
            value = state.description,
            onValueChange = { onEvent(CreateTestEvent.DescriptionChanged(it)) },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 90.dp),
            label = { Text("Description") }
        )

        Spacer(Modifier.height(12.dp))

        // Duration row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Duration", fontWeight = FontWeight.SemiBold)
                Text(
                    text = "Time in minutes",
                    color = TextSecondary,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedButton(
                    onClick = { onEvent(CreateTestEvent.DurationChanged(state.durationMinutes - 1)) },
                    enabled = !state.isPublishing
                ) { Text("-") }

                Spacer(Modifier.width(10.dp))
                Text("${state.durationMinutes} min", fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.width(10.dp))

                OutlinedButton(
                    onClick = { onEvent(CreateTestEvent.DurationChanged(state.durationMinutes + 1)) },
                    enabled = !state.isPublishing
                ) { Text("+") }
            }
        }

        Spacer(Modifier.height(14.dp))

        // Actions
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = { onEvent(CreateTestEvent.AddQuestion) },
                enabled = !state.isPublishing,
                modifier = Modifier.weight(1f)
            ) {
                Text("Add Question")
            }

            Button(
                onClick = { onEvent(CreateTestEvent.PublishClicked) },
                enabled = !state.isPublishing,
                modifier = Modifier.weight(1f)
            ) {
                if (state.isPublishing) {
                    CircularProgressIndicator(
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                }
                Text("Publish")
            }
        }

        Spacer(Modifier.height(14.dp))

        if (state.questions.isEmpty()) {
            Text(
                text = "No questions yet. Tap “Add Question”.",
                color = TextSecondary,
                style = MaterialTheme.typography.bodyMedium
            )
            return
        }

        // Questions list
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            itemsIndexed(state.questions) { qIndex, q ->
                QuestionCard(
                    qIndex = qIndex,
                    q = q,
                    enabled = !state.isPublishing,
                    onAddOption = { onEvent(CreateTestEvent.AddOption(qIndex)) },
                    onQuestionTextChange = { onEvent(CreateTestEvent.QuestionTextChanged(qIndex, it)) },
                    onOptionTextChange = { optIndex, v ->
                        onEvent(CreateTestEvent.OptionTextChanged(qIndex, optIndex, v))
                    },
                    onCorrectChange = { correctIndex ->
                        onEvent(CreateTestEvent.CorrectChanged(qIndex, correctIndex))
                    }
                )
            }
        }
    }
}

@Composable
private fun QuestionCard(
    qIndex: Int,
    q: QuestionForm,
    enabled: Boolean,
    onAddOption: () -> Unit,
    onQuestionTextChange: (String) -> Unit,
    onOptionTextChange: (Int, String) -> Unit,
    onCorrectChange: (Int) -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors()
    ) {
        Column(Modifier.padding(14.dp)) {
            Text("Question ${qIndex + 1}", fontWeight = FontWeight.SemiBold)

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = q.text,
                onValueChange = onQuestionTextChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Question text") }
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = "Options (select the correct one)",
                color = TextSecondary,
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(Modifier.height(6.dp))

            q.options.forEachIndexed { optIndex, opt ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = q.correctIndex == optIndex,
                        onClick = { onCorrectChange(optIndex) },
                        enabled = enabled
                    )

                    Spacer(Modifier.width(6.dp))

                    OutlinedTextField(
                        value = opt,
                        onValueChange = { onOptionTextChange(optIndex, it) },
                        modifier = Modifier.weight(1f),
                        label = { Text("Option ${('A'.code + optIndex).toChar()}") },
                        singleLine = true,
                        enabled = enabled
                    )
                }
                Spacer(Modifier.height(8.dp))
            }

            OutlinedButton(
                onClick = onAddOption,
                enabled = enabled,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Add Option")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun CreateTestScreenPreview() {
    CreateTestScreen(
        state = CreateTestUiState(
            courseId = 1,
            title = "Midterm Quiz",
            description = "Basics of Kotlin",
            durationMinutes = 15,
            questions = listOf(
                QuestionForm(
                    text = "What is Kotlin?",
                    options = listOf("A language", "A database"),
                    correctIndex = 0
                ),
                QuestionForm(
                    text = "Which is immutable?",
                    options = listOf("val", "var", "lateinit"),
                    correctIndex = 0
                )
            )
        ),
        onEvent = {},
        modifier = Modifier
    )
}
