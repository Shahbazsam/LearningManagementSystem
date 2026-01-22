package com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.StudentMainScreenAction
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.StudentMainScreenState
import com.example.learningmanagementsystem.ui.components.CustomButton
import com.example.learningmanagementsystem.ui.components.CustomTextField
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.LearningManagementSystemTheme
import com.example.learningmanagementsystem.ui.theme.PrimaryBlue


@Composable
fun AddCourseDialog(
    state: StudentMainScreenState,
    onEvent: (StudentMainScreenAction) -> Unit,
) {
    AlertDialog(
        onDismissRequest = {
            onEvent(StudentMainScreenAction.HideDialog)
        },
        title = { Text(text = "Add Course") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CustomTextField(
                    stateError = null,
                    value = state.invitationCode,
                    onValueChange = { onEvent(StudentMainScreenAction.OnInvitationCodeChange(it)) },
                    label = "Invitation Code",
                    placeHolder = "enter your code",
                    isPassword = false
                )
            }
        },
        containerColor = BackGround,
        confirmButton = {
            CustomButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
                    .size(60.dp),
                isLoading = state.isLoading,
                containerColor = PrimaryBlue,
                labelColor = BackGround,
                label = "Join",
            ) { onEvent(StudentMainScreenAction.Submit) }
        }
    )
}


@Preview(showBackground = true)
@Composable
fun DialogPrev() {
    var state by remember { mutableStateOf(StudentMainScreenState()) }
    LearningManagementSystemTheme {
        AddCourseDialog(
            state = state,
            onEvent = { e ->
                when (e) {
                    StudentMainScreenAction.HideDialog -> {}
                    is StudentMainScreenAction.OnInvitationCodeChange -> {
                        state = state.copy(
                            invitationCode = e.invitationCode
                        )
                    }

                    StudentMainScreenAction.ShowDialog -> {}
                    StudentMainScreenAction.Submit -> {}
                    StudentMainScreenAction.Retry -> {}
                }
            }
        )
    }
}