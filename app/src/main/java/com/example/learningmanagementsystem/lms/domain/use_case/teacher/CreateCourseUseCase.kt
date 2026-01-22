package com.example.learningmanagementsystem.lms.domain.use_case.teacher

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.mappers.toDto
import com.example.learningmanagementsystem.lms.domain.model.MakeCourseModel
import com.example.learningmanagementsystem.lms.domain.repository.TeacherCourseRepository

class CreateCourseUseCase(
    private val teacherCourseRepository: TeacherCourseRepository
) {
    suspend operator fun invoke(makeCourseModel: MakeCourseModel) : Result<Unit , DataError.Remote>{
        return teacherCourseRepository
            .makeCourse(
                makeCourseModel.toDto()
            )
    }
}