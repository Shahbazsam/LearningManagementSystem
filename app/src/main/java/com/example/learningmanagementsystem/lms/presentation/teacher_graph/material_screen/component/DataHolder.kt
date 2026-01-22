package com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.component

import android.net.Uri


data class DataHolder(
    val title: String,
    val description: String,
    val topic: String,
    val courseId: Int,
    val uri: Uri?,
    val attachmentUrl: String?
)
