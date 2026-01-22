package com.example.learningmanagementsystem.lms.data.dtos

import kotlinx.serialization.Serializable


@Serializable
data class MakeCourseDto(
    val title: String,
    val description: String
)
