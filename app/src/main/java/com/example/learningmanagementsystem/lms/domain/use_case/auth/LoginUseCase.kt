package com.example.learningmanagementsystem.lms.domain.use_case.auth

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.dtos.LoginRequestDto
import com.example.learningmanagementsystem.lms.data.mappers.toModel
import com.example.learningmanagementsystem.lms.domain.model.RegisterAndLoginResponseModel
import com.example.learningmanagementsystem.lms.domain.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(loginRequestDto: LoginRequestDto): Result<RegisterAndLoginResponseModel, DataError.Remote> {
        return authRepository
            .login(loginRequestDto = loginRequestDto)
            .map { result ->
                result.toModel()
            }
    }
}