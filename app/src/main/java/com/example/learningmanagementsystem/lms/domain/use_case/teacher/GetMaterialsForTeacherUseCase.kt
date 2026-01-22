package com.example.learningmanagementsystem.lms.domain.use_case.teacher

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.mappers.student.toModel
import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel
import com.example.learningmanagementsystem.lms.domain.repository.TeacherMaterialRepository

class GetMaterialsForTeacherUseCase(
    private val teacherMaterialRepository: TeacherMaterialRepository
) {
    suspend operator fun invoke(courseId: Int): Result<List<GetMaterialsRequestModel>, DataError.Remote> {
        return teacherMaterialRepository
            .getMaterials(courseId = courseId)
            .map { materials ->
                materials.map { material ->
                    material.toModel()
                }
            }
    }
}