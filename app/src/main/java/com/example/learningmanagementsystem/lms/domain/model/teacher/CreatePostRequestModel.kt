package com.example.learningmanagementsystem.lms.domain.model.teacher


data class CreatePostRequestModel(
    val title: String,
    val description: String,
    val topic: String,
    val courseId: Int,
    val fileDataBase64: String?,
    val fileName: String?,
    val contentType: String?,
    val attachmentUrl: String?
)
