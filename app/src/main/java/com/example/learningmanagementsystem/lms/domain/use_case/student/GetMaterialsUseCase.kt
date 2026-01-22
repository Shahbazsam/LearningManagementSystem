package com.example.learningmanagementsystem.lms.domain.use_case.student

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.mappers.student.toModel
import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel
import com.example.learningmanagementsystem.lms.domain.repository.StudentMaterialsRepository

class GetMaterialsUseCase(
    private val studentMaterialsRepository: StudentMaterialsRepository
) {
    suspend operator fun invoke(courseId: Int): Result<List<GetMaterialsRequestModel>, DataError.Remote> {
        return studentMaterialsRepository
            .getMaterials(courseId = courseId)
            .map { materials ->
                materials.map { material ->
                    material.toModel()
                }
            }
    }
}