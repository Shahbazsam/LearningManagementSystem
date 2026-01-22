package com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.component.CreatePostItem
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.component.TeacherMaterialCard
import com.example.learningmanagementsystem.ui.components.ErrorScreen
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.TextPrimary
import com.example.learningmanagementsystem.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel

@Composable
fun TeacherMaterialScreenRoot(
    courseId: Int,
    onMaterialClick: (GetMaterialsRequestModel) -> Unit,
    onCreateTestClick: () -> Unit,
    viewModel: TeacherMaterialScreenViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    LaunchedEffect(courseId) {
        viewModel.onEvent(TeacherMaterialScreenEvent.OnCourseChanged(courseId))
    }

    LaunchedEffect(Unit) {
        viewModel.responseEvents.collect { events ->
            when (events) {
                is SuccessAndErrorEvents.Error -> {
                    makeToast(context, events.message)
                }

                is SuccessAndErrorEvents.Success -> {
                    makeToast(context, events.message)
                }
            }
        }
    }

    when {
        state.isGettingMaterialError -> {
            ErrorScreen { viewModel.onEvent(TeacherMaterialScreenEvent.Retry) }
        }

        else -> {
            TeacherMaterialScreen(
                state = state,
                onEvent = { event ->
                    viewModel.onEvent(event)
                },
                onMaterialClick = onMaterialClick,
                onCreateTestClick = onCreateTestClick
            )
        }
    }
}

@Composable
fun TeacherMaterialScreen(
    state: TeacherMaterialScreenState,
    onEvent: (TeacherMaterialScreenEvent) -> Unit,
    onMaterialClick: (GetMaterialsRequestModel) -> Unit,
    onCreateTestClick: () -> Unit,
) {
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { contentUri ->
        contentUri?.let { onEvent(TeacherMaterialScreenEvent.OnFileChanged(it)) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Materials",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "Upload materials or manage existing ones",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                OutlinedButton(
                    onClick = onCreateTestClick,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Create Test")
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                CreatePostItem(
                    state = state,
                    onEvent = onEvent,
                    onGetFile = { filePickerLauncher.launch("*/*") }
                )
            }

            items(state.materials, key = { it.id }) { material ->
                TeacherMaterialCard(
                    material = material,
                    onMaterialClick = onMaterialClick,
                    onDeleteClick = onEvent
                )
            }
        }
    }
}

