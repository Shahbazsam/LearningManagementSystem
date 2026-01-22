package com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen

import android.net.Uri
import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel

data class TeacherMaterialScreenState(
    val courseId: Int? = null,
    val materials: List<GetMaterialsRequestModel> = emptyList(),

    val title: String = "",
    val titleError: String? = null,
    val description: String = "",
    val descriptionError: String? = null,
    val topic: String = "",
    val topicError: String? = null,
    val file: Uri? = null,
    val attachmentUrl: String? = null,

    val isLoadingMaterials: Boolean = true,
    val isGettingMaterialError: Boolean = false,

    val isLoadingCreatingPost: Boolean = false,
)
