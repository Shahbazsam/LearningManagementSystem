package com.example.learningmanagementsystem.lms.data.mappers

import com.example.learningmanagementsystem.lms.data.dtos.JoinCourseRequestDto
import com.example.learningmanagementsystem.lms.domain.model.JoinCourseRequestModel

fun JoinCourseRequestModel.toDto(): JoinCourseRequestDto{
    return JoinCourseRequestDto(
        invitationCode = invitationCode
    )
}