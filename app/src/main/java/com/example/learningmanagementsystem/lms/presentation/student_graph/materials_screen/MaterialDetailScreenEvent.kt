package com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen

import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel

sealed interface MaterialDetailScreenEvent {
    data class OnMaterialChange(val material : GetMaterialsRequestModel) : MaterialDetailScreenEvent
    data class MarkAsRead(val id : Int) : MaterialDetailScreenEvent
}