package com.example.learningmanagementsystem.lms.domain.use_case.admin

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.mappers.toDto
import com.example.learningmanagementsystem.lms.domain.model.admin.ApproveOrRejectCourseModel
import com.example.learningmanagementsystem.lms.domain.repository.AdminRepository

class ApproveOrRejectUseCase(
    private val adminRepository: AdminRepository
) {
    suspend operator fun invoke(approveOrRejectCourseModel: ApproveOrRejectCourseModel) : Result<Unit, DataError.Remote> {
        return adminRepository.approveOrRejectCourse(
            approveOrRejectCourseDto = approveOrRejectCourseModel.toDto()
        )
    }
}