package com.example.learningmanagementsystem.lms.data.mappers

import com.example.learningmanagementsystem.lms.data.dtos.ApproveStudentDto
import com.example.learningmanagementsystem.lms.domain.model.ApproveStudentModel


fun ApproveStudentModel.toDto(): ApproveStudentDto{
    return ApproveStudentDto(
        enrollmentId = enrollmentId,
        approve = approve
    )
}