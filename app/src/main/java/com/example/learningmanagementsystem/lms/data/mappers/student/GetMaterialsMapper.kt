package com.example.learningmanagementsystem.lms.data.mappers.student

import com.example.learningmanagementsystem.lms.data.dtos.student.GetMaterialsRequestDto
import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel


fun GetMaterialsRequestDto.toModel() : GetMaterialsRequestModel {
    return GetMaterialsRequestModel(
        id = id,
        title = title,
        description = description,
        type = type,
        topic = topic,
        fileName = fileName,
        contentType = contentType,
        fileSize = fileSize,
        hasFileData = hasFileData,
        fileUrl = fileUrl,
        courseId = courseId,
        courseName = courseName,
        uploadedAt = uploadedAt,
        uploadedBy = uploadedBy,
        isRead = isRead
    )
}