package com.example.learningmanagementsystem.lms.data.mappers

import com.example.learningmanagementsystem.lms.data.dtos.admin.ApproveOrRejectCourseDto
import com.example.learningmanagementsystem.lms.domain.model.admin.ApproveOrRejectCourseModel

fun ApproveOrRejectCourseModel.toDto() : ApproveOrRejectCourseDto{
    return ApproveOrRejectCourseDto(
        courseId = courseId,
        approve = approve,
        rejectReason = rejectReason
    )
}