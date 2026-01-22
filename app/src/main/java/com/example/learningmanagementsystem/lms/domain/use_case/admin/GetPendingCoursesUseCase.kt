package com.example.learningmanagementsystem.lms.domain.use_case.admin

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.mappers.toModel
import com.example.learningmanagementsystem.lms.domain.model.admin.PendingCourseResponseModel
import com.example.learningmanagementsystem.lms.domain.repository.AdminRepository

class GetPendingCoursesUseCase(
    private val adminRepository: AdminRepository
) {
    suspend operator fun invoke(): Result<List<PendingCourseResponseModel>, DataError.Remote> {
        return adminRepository.getPendingCourses()
            .map { coursesList ->
                coursesList.map { course ->
                    course.toModel()
                }
            }
    }
}