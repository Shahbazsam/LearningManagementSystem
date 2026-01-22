package com.example.learningmanagementsystem.lms.data.repository

import com.example.learningmanagementsystem.core.data.safeCall
import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.ApprovalRequestDto
import com.example.learningmanagementsystem.lms.data.dtos.ApproveStudentDto
import com.example.learningmanagementsystem.lms.data.dtos.CourseResponseDto
import com.example.learningmanagementsystem.lms.data.dtos.MakeCourseDto
import com.example.learningmanagementsystem.lms.domain.repository.TeacherCourseRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.contentType
import io.ktor.http.ContentType

class TeacherCourseRepositoryImpl(
    private val httpClient: HttpClient
): TeacherCourseRepository {
    override suspend fun getMyCourses(): Result<List<CourseResponseDto>, DataError.Remote> {
        return safeCall<List<CourseResponseDto>> {
            httpClient.get(
                urlString = "/api/Courses/my-courses"
            )
        }
    }

    override suspend fun makeCourse(makeCourseDto: MakeCourseDto): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            httpClient.post (
                urlString = "/api/Courses"
            ){
                contentType(ContentType.Application.Json)
                setBody(makeCourseDto)
            }
        }
    }

    override suspend fun getEnrollmentRequest(courseId: Int): Result<List<ApprovalRequestDto>, DataError.Remote> {
        return safeCall<List<ApprovalRequestDto>> {
            httpClient.get(
                urlString = "/api/Courses/$courseId/enrollment-requests"
            )
        }
    }

    override suspend fun approveStudent(approveStudentDto: ApproveStudentDto): Result<Unit, DataError.Remote> {
        return safeCall<Unit>{
            httpClient.post(
                urlString = "/api/Courses/enrollment/approve"
            ){
                contentType(ContentType.Application.Json)
                setBody(approveStudentDto)
            }
        }
    }
}