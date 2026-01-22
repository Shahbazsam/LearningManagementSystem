package com.example.learningmanagementsystem.lms.data.repository

import com.example.learningmanagementsystem.lms.data.dtos.RegisterRequestDto
import com.example.learningmanagementsystem.lms.data.dtos.RegisterAndLoginResponseDto
import com.example.learningmanagementsystem.lms.domain.repository.AuthRepository
import com.example.learningmanagementsystem.core.data.safeCall
import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.LoginRequestDto
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthRepositoryImpl(
    private val httpClient: HttpClient
) : AuthRepository {
    override suspend fun register(registerRequestDto: RegisterRequestDto): Result<RegisterAndLoginResponseDto, DataError.Remote> {
        return safeCall<RegisterAndLoginResponseDto> {
            httpClient.post(
                urlString = "/api/Auth/register"
            ){
                contentType(ContentType.Application.Json)
                setBody(registerRequestDto)
            }
        }
    }

    override suspend fun login(loginRequestDto: LoginRequestDto): Result<RegisterAndLoginResponseDto, DataError.Remote> {
        return safeCall<RegisterAndLoginResponseDto> {
            httpClient.post(
                urlString = "/api/Auth/login"
            ){
                contentType(ContentType.Application.Json)
                setBody(loginRequestDto)
            }
        }
    }
}