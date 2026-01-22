package com.example.learningmanagementsystem.lms.data.mappers

import com.example.learningmanagementsystem.lms.data.dtos.RegisterAndLoginResponseDto
import com.example.learningmanagementsystem.lms.domain.model.RegisterAndLoginResponseModel


fun RegisterAndLoginResponseDto.toModel() : RegisterAndLoginResponseModel{
    return RegisterAndLoginResponseModel(
        userId = userId,
        firstName = firstName,
        lastName = lastName,
        email = email,
        role = role,
        canStudy = canStudy,
        canTeach = canTeach,
        groupClass = groupClass,
        token = token
    )
}