package com.example.learningmanagementsystem.lms.data.repository

import com.example.learningmanagementsystem.core.data.safeCall
import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.student.GetMaterialsRequestDto
import com.example.learningmanagementsystem.lms.data.dtos.student.MarkAsReadResponseDto
import com.example.learningmanagementsystem.lms.domain.repository.StudentMaterialsRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class StudentMaterialsRepositoryImpl(
    private val httpClient: HttpClient
) : StudentMaterialsRepository {
    override suspend fun getMaterials(courseId: Int): Result<List<GetMaterialsRequestDto>, DataError.Remote> {
        return safeCall<List<GetMaterialsRequestDto>> {
            httpClient.get(
                urlString = "/api/Materials/course/$courseId"
            )
        }
    }

    override suspend fun markAsRead(markAsReadResponseDto: MarkAsReadResponseDto): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            httpClient.post(
                urlString = "/api/Materials/mark-as-read"
            ) {
                contentType(ContentType.Application.Json)
                setBody(markAsReadResponseDto)
            }
        }
    }
}