package com.example.learningmanagementsystem.lms.data.dtos.teacher

import kotlinx.serialization.Serializable


@Serializable
data class CreatePostRequestDto(
    val title: String,
    val description: String,
    val topic: String,
    val courseId: Int,
    val fileDataBase64: String?,
    val fileName: String?,
    val contentType: String?,
    val attachmentUrl: String?
)




