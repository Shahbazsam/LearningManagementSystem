package com.example.learningmanagementsystem.lms.domain.use_case.teacher

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.mappers.toModel
import com.example.learningmanagementsystem.lms.domain.model.ApprovalRequestModel
import com.example.learningmanagementsystem.lms.domain.repository.TeacherCourseRepository

class GetEnrollmentRequestUseCase(
    private val teacherCourseRepository: TeacherCourseRepository
) {
    suspend operator fun invoke(courseId: Int): Result<List<ApprovalRequestModel>, DataError.Remote> {
        return teacherCourseRepository
            .getEnrollmentRequest(courseId)
            .map { responseList ->
                responseList.map { response ->
                    response.toModel()
                }
            }

    }
}