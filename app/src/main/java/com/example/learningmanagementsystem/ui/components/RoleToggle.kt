package com.example.learningmanagementsystem.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.learningmanagementsystem.lms.data.dtos.UserRole
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.SecondaryBlueMedium
import com.example.learningmanagementsystem.ui.theme.TextSecondary


@Composable
fun RoleToggle(
    leftText: String = "Student",
    rightText: String = "Teacher",
    role: UserRole,
    onRoleChange: (UserRole) -> Unit
) {
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(SecondaryBlueMedium)
    ) {
        val buttonModifier = Modifier
            .weight(1f)
            .height(44.dp)
            .padding(2.dp)

        val isStudent = role == UserRole.Student
        val isTeacher = role == UserRole.Teacher

        Button(
            onClick = { if (!isStudent) onRoleChange(UserRole.Student) },
            modifier = buttonModifier,
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isStudent) BackGround else Color.Transparent,
                contentColor = TextSecondary
            ),
            elevation = null
        ) {
            Text(leftText)
        }

        Button(
            onClick = { if (!isTeacher) onRoleChange(UserRole.Teacher) },
            modifier = buttonModifier,
            shape = RoundedCornerShape(20.dp),
            elevation = null,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isTeacher) BackGround else Color.Transparent,
                contentColor = TextSecondary
            ),
        ) {
            Text(rightText)
        }
    }

}