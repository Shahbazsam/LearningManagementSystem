package com.example.learningmanagementsystem.lms.domain.use_case.teacher

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.mappers.toDto
import com.example.learningmanagementsystem.lms.domain.model.ApproveStudentModel
import com.example.learningmanagementsystem.lms.domain.repository.TeacherCourseRepository

class ApproveStudentUseCase(
    private val teacherCourseRepository: TeacherCourseRepository
) {
    suspend operator fun invoke(approveStudentModel: ApproveStudentModel): Result<Unit, DataError.Remote>{
        return teacherCourseRepository
            .approveStudent(approveStudentModel.toDto())
    }
}