package com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen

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
import com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen.component.MaterialCard
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.ui.components.ErrorScreen
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel


@Composable
fun MaterialScreenRoot(
    courseId : Int,
    onMaterialClick : (GetMaterialsRequestModel) -> Unit,
    onTestsClick: () -> Unit,
    viewModel: MaterialsScreenViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    viewModel.onEvent(MaterialScreenEvent.OnCourseIdChanged(courseId = courseId))

    LaunchedEffect(Unit) {
        viewModel.responseEvents.collect { events ->
            when(events){
                is SuccessAndErrorEvents.Error -> {
                    makeToast(context , events.message)
                }
                is SuccessAndErrorEvents.Success -> {
                    makeToast(context , events.message)
                }
            }
        }
    }

    when {
        state.isError -> {
            ErrorScreen { viewModel.onEvent(MaterialScreenEvent.Retry) }
        }
        else -> {
            MaterialScreen(
                state = state,
                onMaterialClick = onMaterialClick,
                onTestsClick = onTestsClick
            )
        }
    }
}

@Composable
fun MaterialScreen(
    state: MaterialsScreenState,
    onMaterialClick: (GetMaterialsRequestModel) -> Unit,
    onTestsClick: () -> Unit
) {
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
                        text = "View course materials and progress",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                OutlinedButton(
                    onClick = onTestsClick,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Tests")
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(state.materials, key = { it.id }) { material ->
                MaterialCard(
                    onMaterialClick = onMaterialClick,
                    material = material
                )
            }
        }
    }
}
