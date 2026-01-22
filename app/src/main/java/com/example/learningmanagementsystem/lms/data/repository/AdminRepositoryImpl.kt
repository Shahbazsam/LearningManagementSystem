package com.example.learningmanagementsystem.lms.data.repository

import com.example.learningmanagementsystem.core.data.safeCall
import com.example.learningmanagementsystem.core.domain.Constants
import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.admin.ApproveOrRejectCourseDto
import com.example.learningmanagementsystem.lms.data.dtos.admin.PendingCourseResponseDto
import com.example.learningmanagementsystem.lms.domain.repository.AdminRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AdminRepositoryImpl(
    private val httpClient: HttpClient
) : AdminRepository {
    override suspend fun getPendingCourses(): Result<List<PendingCourseResponseDto>, DataError.Remote> {
        return safeCall<List<PendingCourseResponseDto>> {
            httpClient.get(
                urlString = Constants.ADMIN_COURSES + "pending"
            )
        }
    }

    override suspend fun approveOrRejectCourse(approveOrRejectCourseDto: ApproveOrRejectCourseDto): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            httpClient.post (
                urlString = Constants.ADMIN_COURSES + "approve"
            ){
                contentType(ContentType.Application.Json)
                setBody(approveOrRejectCourseDto)
            }
        }
    }

    override suspend fun getAllCourses(): Result<List<PendingCourseResponseDto>, DataError.Remote> {
        return safeCall<List<PendingCourseResponseDto>>{
            httpClient.get(
                urlString = Constants.ADMIN_COURSES + "all"
            )
        }
    }

    override suspend fun deleteCourse(id: Int): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            httpClient.delete (
                urlString = Constants.ADMIN_COURSES + "$id"
            )
        }
    }
}