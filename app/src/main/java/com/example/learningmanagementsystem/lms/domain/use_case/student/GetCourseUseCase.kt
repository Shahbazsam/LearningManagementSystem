package com.example.learningmanagementsystem.lms.domain.use_case.student

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.mappers.toModel
import com.example.learningmanagementsystem.lms.domain.model.CourseResponseModel
import com.example.learningmanagementsystem.lms.domain.repository.StudentCourseRepository

class GetCourseUseCase(
    private val studentCourseRepository: StudentCourseRepository
) {
    suspend operator fun invoke(): Result<List<CourseResponseModel>, DataError.Remote> {
        return studentCourseRepository
            .getCourses()
            .map { responseList ->
                responseList.map {
                    it.toModel()
                }
            }
    }
}