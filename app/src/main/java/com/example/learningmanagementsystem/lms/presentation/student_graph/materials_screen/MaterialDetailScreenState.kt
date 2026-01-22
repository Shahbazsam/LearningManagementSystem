package com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen

import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel

data class MaterialDetailScreenState(
    val material : GetMaterialsRequestModel? = null,
    val isLoading : Boolean = false,
    val isError : Boolean = false
)
