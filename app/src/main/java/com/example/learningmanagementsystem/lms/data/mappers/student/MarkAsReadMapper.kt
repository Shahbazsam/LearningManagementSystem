package com.example.learningmanagementsystem.lms.data.mappers.student

import com.example.learningmanagementsystem.lms.data.dtos.student.MarkAsReadResponseDto
import com.example.learningmanagementsystem.lms.domain.model.student.MarkAsReadResponseModel

fun MarkAsReadResponseModel.toDto() : MarkAsReadResponseDto{
    return MarkAsReadResponseDto(
        materialId = materialId
    )
}