package com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.learningmanagementsystem.lms.domain.model.CourseResponseModel
import com.example.learningmanagementsystem.ui.theme.PrimaryBlue
import com.example.learningmanagementsystem.ui.theme.SecondaryBlueLight
import com.example.learningmanagementsystem.ui.theme.SecondaryBlueMedium
import com.example.learningmanagementsystem.ui.theme.SecondaryGray
import com.example.learningmanagementsystem.ui.theme.TextPrimary
import com.example.learningmanagementsystem.ui.theme.TextSecondary
import kotlin.math.absoluteValue

@Composable
fun CourseCard(
    course: CourseResponseModel,
    onCourseClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val container = MaterialTheme.colorScheme.primaryContainer

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { onCourseClick(course.id) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = container),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = course.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                AssistChip(
                    onClick = {},
                    enabled = false,
                    label = { Text(course.invitationCode) }
                )
            }

            Text(
                text = course.description.ifBlank { "No description" },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "By ${course.teacherName}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = course.createdAt,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}





@Preview(showBackground = true)
@Composable
fun CourseCardPrev() {
    CourseCard(

        course = CourseResponseModel(
            id = 1,
            title = "English",
            description = "first year course",
            invitationCode = "avcbbbc",
            teacherName = "Pizdyet suka",
            teacherId = 123,
            createdAt = "Your Mothers home"
        ),
        onCourseClick = {}
    )
}