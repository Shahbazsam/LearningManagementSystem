package com.example.learningmanagementsystem.lms.data.mappers

import com.example.learningmanagementsystem.lms.data.dtos.MakeCourseDto
import com.example.learningmanagementsystem.lms.domain.model.MakeCourseModel


fun MakeCourseModel.toDto(): MakeCourseDto{
    return MakeCourseDto(
        title = title,
        description = description
    )
}