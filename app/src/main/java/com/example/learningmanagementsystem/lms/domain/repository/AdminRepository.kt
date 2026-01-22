package com.example.learningmanagementsystem.lms.domain.repository

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.admin.ApproveOrRejectCourseDto
import com.example.learningmanagementsystem.lms.data.dtos.admin.PendingCourseResponseDto

interface AdminRepository {
    suspend fun getPendingCourses() : Result<List<PendingCourseResponseDto>, DataError.Remote>
    suspend fun approveOrRejectCourse(approveOrRejectCourseDto: ApproveOrRejectCourseDto) : Result<Unit , DataError.Remote>
    suspend fun getAllCourses() : Result<List<PendingCourseResponseDto> , DataError.Remote>
    suspend fun deleteCourse(id: Int): Result<Unit, DataError.Remote>
}