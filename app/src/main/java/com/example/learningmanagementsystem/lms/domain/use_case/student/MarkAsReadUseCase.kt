package com.example.learningmanagementsystem.lms.domain.use_case.student

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.mappers.student.toDto
import com.example.learningmanagementsystem.lms.domain.model.student.MarkAsReadResponseModel
import com.example.learningmanagementsystem.lms.domain.repository.StudentMaterialsRepository

class MarkAsReadUseCase(
    private val studentMaterialsRepository: StudentMaterialsRepository
) {
    suspend operator fun invoke(markAsReadResponseModel: MarkAsReadResponseModel): Result<Unit, DataError.Remote> {
        return studentMaterialsRepository
            .markAsRead(
                markAsReadResponseModel.toDto()
            )

    }
}