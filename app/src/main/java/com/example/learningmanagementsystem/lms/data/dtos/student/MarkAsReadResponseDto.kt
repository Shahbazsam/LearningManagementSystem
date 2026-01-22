package com.example.learningmanagementsystem.lms.data.dtos.student

import kotlinx.serialization.Serializable


@Serializable
data class MarkAsReadResponseDto(
    val materialId : Int
)
