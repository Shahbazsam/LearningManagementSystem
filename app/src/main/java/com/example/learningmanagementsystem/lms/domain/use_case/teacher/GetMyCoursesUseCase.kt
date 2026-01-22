package com.example.learningmanagementsystem.lms.domain.use_case.teacher

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.mappers.toModel
import com.example.learningmanagementsystem.lms.domain.model.CourseResponseModel
import com.example.learningmanagementsystem.lms.domain.repository.TeacherCourseRepository

class GetMyCoursesUseCase(
    private val teacherCourseRepository: TeacherCourseRepository
) {
    suspend operator fun invoke(): Result<List<CourseResponseModel>, DataError.Remote> {
        return teacherCourseRepository
            .getMyCourses()
            .map { response ->
                response.map {
                    it.toModel()
                }
            }
    }

}