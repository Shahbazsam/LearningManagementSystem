package com.example.learningmanagementsystem.lms.data.mappers.teacher

import com.example.learningmanagementsystem.lms.data.dtos.teacher.CreatePostRequestDto
import com.example.learningmanagementsystem.lms.domain.model.teacher.CreatePostRequestModel

fun CreatePostRequestModel.toDto(): CreatePostRequestDto {
    return CreatePostRequestDto(
        title = title,
        description = description,
        topic = topic,
        courseId = courseId,
        fileDataBase64 = fileDataBase64,
        fileName = fileName,
        contentType = contentType,
        attachmentUrl = attachmentUrl
    )
}