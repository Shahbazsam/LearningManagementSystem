package com.example.learningmanagementsystem.lms.data.mappers

import com.example.learningmanagementsystem.lms.data.dtos.CourseResponseDto
import com.example.learningmanagementsystem.lms.domain.model.CourseResponseModel

fun CourseResponseDto.toModel() : CourseResponseModel{
    return CourseResponseModel(
        id = id,
        title = title,
        description = description,
        invitationCode = invitationCode,
        teacherName = teacherName,
        teacherId = teacherId,
        createdAt = createdAt
    )
}