package com.example.learningmanagementsystem.lms.domain.repository

import com.example.learningmanagementsystem.lms.data.dtos.RegisterRequestDto
import com.example.learningmanagementsystem.lms.data.dtos.RegisterAndLoginResponseDto
import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.LoginRequestDto

interface AuthRepository {
    suspend fun register(registerRequestDto: RegisterRequestDto): Result<RegisterAndLoginResponseDto, DataError.Remote>
    suspend fun login(loginRequestDto: LoginRequestDto): Result<RegisterAndLoginResponseDto, DataError.Remote>
}