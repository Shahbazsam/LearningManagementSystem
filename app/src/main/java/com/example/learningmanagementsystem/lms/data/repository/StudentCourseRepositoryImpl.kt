package com.example.learningmanagementsystem.lms.data.repository

import com.example.learningmanagementsystem.core.data.safeCall
import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.CourseResponseDto
import com.example.learningmanagementsystem.lms.data.dtos.JoinCourseRequestDto
import com.example.learningmanagementsystem.lms.domain.repository.StudentCourseRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class StudentCourseRepositoryImpl(
    private val httpClient: HttpClient
): StudentCourseRepository {
    override suspend fun getCourses(): Result<List<CourseResponseDto>, DataError.Remote> {
        return safeCall<List<CourseResponseDto>> {
            httpClient.get(
                urlString = "/api/Courses/my-courses"
            )
        }
    }

    override suspend fun joinCourse(joinCourseRequestDto: JoinCourseRequestDto): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            httpClient.post(
                urlString = "/api/Courses/join"
            ) {
                contentType(ContentType.Application.Json)
                setBody(joinCourseRequestDto)
            }
        }
    }
}