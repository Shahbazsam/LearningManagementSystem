package com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen.TeacherMainScreenEvent
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen.TeacherMainScreenState
import com.example.learningmanagementsystem.ui.components.CustomButton
import com.example.learningmanagementsystem.ui.components.CustomTextField
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.PrimaryBlue

@Composable
fun MakeNewCourseDialog(
    state: TeacherMainScreenState,
    onEvent: (TeacherMainScreenEvent) -> Unit
) {
    AlertDialog(
        onDismissRequest = {
            onEvent(TeacherMainScreenEvent.HideDialog)
        },
        title = { Text(text = "Add Course") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CustomTextField(
                    stateError = state.titleError,
                    value = state.title,
                    onValueChange = { onEvent(TeacherMainScreenEvent.OnTitleChanged(it)) },
                    label = "Title",
                    placeHolder = "enter the title",
                    isPassword = false
                )
                CustomTextField(
                    stateError = state.descriptionError,
                    value = state.description,
                    onValueChange = { onEvent(TeacherMainScreenEvent.OnDescriptionChanges(it)) },
                    label = "Description",
                    placeHolder = "enter the description",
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
                isLoading = state.isMakingCourseLoading,
                containerColor = PrimaryBlue,
                labelColor = BackGround,
                label = "Create",
            ) { onEvent(TeacherMainScreenEvent.Submit) }
        }
    )
}