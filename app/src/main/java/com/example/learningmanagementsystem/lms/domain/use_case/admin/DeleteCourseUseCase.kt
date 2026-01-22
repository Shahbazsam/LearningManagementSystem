package com.example.learningmanagementsystem.lms.domain.use_case.admin

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.domain.repository.AdminRepository

class DeleteCourseUseCase(
    private val adminRepository: AdminRepository
) {
    suspend operator fun invoke(id : Int) : Result<Unit , DataError.Remote>{
        return adminRepository.deleteCourse(id)
    }
}