package com.example.learningmanagementsystem.lms.data.mappers

import com.example.learningmanagementsystem.lms.data.dtos.ApprovalRequestDto
import com.example.learningmanagementsystem.lms.domain.model.ApprovalRequestModel

fun ApprovalRequestDto.toModel(): ApprovalRequestModel{
    return ApprovalRequestModel(
        id = id,
        studentId = studentId,
        studentName = studentName,
        studentEmail = studentEmail,
        groupClass = groupClass,
        courseId = courseId,
        courseTitle = courseTitle,
        status = status,
        requestedAt = requestedAt
    )
}