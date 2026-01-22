package com.example.learningmanagementsystem.lms.data.mappers

import com.example.learningmanagementsystem.lms.data.dtos.admin.PendingCourseResponseDto
import com.example.learningmanagementsystem.lms.domain.model.admin.PendingCourseResponseModel


fun PendingCourseResponseDto.toModel() : PendingCourseResponseModel{
    return PendingCourseResponseModel(
        id = id,
        title = title,
        description = description,
        invitationCode = invitationCode,
        teacherName = teacherName,
        teacherId = teacherId,
        status = status,
        rejectionReason = rejectionReason,
        createdAt = createdAt,
        approvedAt = approvedAt
    )
}