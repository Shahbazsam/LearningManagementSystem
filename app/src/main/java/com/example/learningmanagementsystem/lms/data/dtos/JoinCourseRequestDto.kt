package com.example.learningmanagementsystem.lms.data.dtos

import kotlinx.serialization.Serializable


@Serializable
data class JoinCourseRequestDto(
    val invitationCode: String
)
