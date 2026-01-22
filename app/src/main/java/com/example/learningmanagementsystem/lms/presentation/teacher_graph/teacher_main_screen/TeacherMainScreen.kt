package com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.core.presentation.FabSpec
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen.components.MakeNewCourseDialog
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen.components.TeacherCourseCard
import com.example.learningmanagementsystem.ui.components.ErrorScreen
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel

@Composable
fun TeacherMainScreenRoot(
    viewModel: TeacherMainScreenViewModel = koinViewModel(),
    onViewRequest: (Int) -> Unit,
    onCourseClick: (Int) -> Unit,
    canSwitchRole: Boolean,
    onSwitchToStudent: () -> Unit,
    setFab: (FabSpec?) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        setFab(
            FabSpec(
                icon = Icons.Default.Add
            ) {
                viewModel.onEvent(TeacherMainScreenEvent.ShowDialog)
            }
        )
    }

    AnimatedVisibility(
        visible = state.isMakingCourse && !state.isError,
        enter = fadeIn() + slideInVertically(),
        exit = fadeOut() + slideOutHorizontally()
    ) {
        MakeNewCourseDialog(
            state = state,
            onEvent = viewModel::onEvent
        )
    }

    LaunchedEffect(Unit) {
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

    when (state.isError) {
        true -> {
            ErrorScreen {
                viewModel.onEvent(TeacherMainScreenEvent.Retry)
            }
        }
        false -> TeacherMainScreen(
            state = state,
            canSwitchRole = canSwitchRole,
            onCourseClick = onCourseClick,
            onSwitchToStudent = onSwitchToStudent,
            onViewRequest = onViewRequest
        )
    }
}


@Composable
fun TeacherMainScreen(
    state: TeacherMainScreenState,
    canSwitchRole: Boolean,
    onCourseClick: (Int) -> Unit,
    onSwitchToStudent: () -> Unit,
    onViewRequest: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround)
    ) {
        if (canSwitchRole) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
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
                            text = "Student mode available",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = "You can also study as a student",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    OutlinedButton(
                        onClick = onSwitchToStudent,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Switch")
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(state.course, key = { it.id }) { course ->
                TeacherCourseCard(
                    course = course,
                    isLoading = state.isLoading,
                    onCourseClick = onCourseClick,
                    onViewRequest = onViewRequest
                )
            }
        }
    }
}
