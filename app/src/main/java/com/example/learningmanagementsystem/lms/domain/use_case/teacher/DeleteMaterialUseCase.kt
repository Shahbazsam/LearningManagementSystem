package com.example.learningmanagementsystem.lms.domain.use_case.teacher

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.domain.repository.TeacherMaterialRepository

class DeleteMaterialUseCase(
    private val teacherMaterialRepository: TeacherMaterialRepository
) {
    suspend operator fun invoke(id: Int): Result<Unit, DataError.Remote> {
        return teacherMaterialRepository
            .deleteMaterial(id = id)
    }
}