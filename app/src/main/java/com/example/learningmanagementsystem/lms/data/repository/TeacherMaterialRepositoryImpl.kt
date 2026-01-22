package com.example.learningmanagementsystem.lms.data.repository

import com.example.learningmanagementsystem.core.data.safeCall
import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.student.GetMaterialsRequestDto
import com.example.learningmanagementsystem.lms.data.dtos.teacher.CreatePostRequestDto
import com.example.learningmanagementsystem.lms.domain.repository.TeacherMaterialRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class TeacherMaterialRepositoryImpl(
    private val httpClient: HttpClient
) : TeacherMaterialRepository {
    override suspend fun createPost(createPostRequestDto: CreatePostRequestDto): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            httpClient.post(
                urlString = "/api/Materials/create-post"
            ) {
                contentType(ContentType.Application.Json)
                setBody(createPostRequestDto)
            }
        }
    }

    override suspend fun getMaterials(courseId: Int): Result<List<GetMaterialsRequestDto>, DataError.Remote> {
        return safeCall<List<GetMaterialsRequestDto>> {
            httpClient.get(
                urlString = "/api/Materials/course/$courseId"
            )
        }
    }

    override suspend fun deleteMaterial(id: Int): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            httpClient.delete(
                urlString = "/api/Materials/$id"
            )
        }
    }
}