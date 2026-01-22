package com.example.learningmanagementsystem.lms.domain.use_case.auth

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.mappers.toDto
import com.example.learningmanagementsystem.lms.data.mappers.toModel
import com.example.learningmanagementsystem.lms.domain.model.RegisterAndLoginResponseModel
import com.example.learningmanagementsystem.lms.domain.model.RegisterRequestModel
import com.example.learningmanagementsystem.lms.domain.repository.AuthRepository

class RegisterUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(registerRequestModel: RegisterRequestModel): Result<RegisterAndLoginResponseModel, DataError.Remote> {
        return authRepository
            .register(registerRequestModel.toDto())
            .map { result ->
                result.toModel()
            }
    }
}