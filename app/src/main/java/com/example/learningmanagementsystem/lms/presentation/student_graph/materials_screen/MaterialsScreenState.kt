package com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen

import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel

data class MaterialsScreenState(
    val materials: List<GetMaterialsRequestModel> = emptyList(),
    val isLoading: Boolean = true,
    val courseId: Int? = null,
    val isError: Boolean = false,
)
