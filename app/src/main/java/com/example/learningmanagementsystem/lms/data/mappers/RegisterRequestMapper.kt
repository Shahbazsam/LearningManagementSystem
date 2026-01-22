package com.example.learningmanagementsystem.lms.data.mappers

import com.example.learningmanagementsystem.lms.data.dtos.RegisterRequestDto
import com.example.learningmanagementsystem.lms.domain.model.RegisterRequestModel


fun RegisterRequestModel.toDto() : RegisterRequestDto{
    return RegisterRequestDto(
        firstName = firstName,
        lastName = lastName,
        email = email,
        password = password,
        role = role.value,
        canTeach = canTeach ,
        canStudy = canStudy,
        groupClass = groupClass
    )
}