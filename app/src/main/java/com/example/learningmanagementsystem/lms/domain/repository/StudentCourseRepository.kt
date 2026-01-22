package com.example.learningmanagementsystem.lms.domain.repository

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.CourseResponseDto
import com.example.learningmanagementsystem.lms.data.dtos.JoinCourseRequestDto

interface StudentCourseRepository {
    suspend fun getCourses(): Result<List<CourseResponseDto> , DataError.Remote>
    suspend fun joinCourse(joinCourseRequestDto: JoinCourseRequestDto): Result<Unit,DataError.Remote>
}