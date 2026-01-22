package com.example.learningmanagementsystem.lms.domain.use_case.student

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.core.domain.map
import com.example.learningmanagementsystem.lms.data.dtos.JoinCourseRequestDto
import com.example.learningmanagementsystem.lms.domain.model.CourseResponseModel
import com.example.learningmanagementsystem.lms.domain.model.JoinCourseRequestModel
import com.example.learningmanagementsystem.lms.domain.repository.StudentCourseRepository

class JoinCourseUseCase(
    private val studentCourseRepository: StudentCourseRepository
) {
    suspend operator fun invoke(joinCourseRequestModel: JoinCourseRequestModel): Result<Unit, DataError.Remote> {
        return studentCourseRepository
            .joinCourse(joinCourseRequestDto = JoinCourseRequestDto(joinCourseRequestModel.invitationCode))

    }

}