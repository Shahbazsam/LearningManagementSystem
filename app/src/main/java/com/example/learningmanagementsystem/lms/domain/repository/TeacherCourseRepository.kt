package com.example.learningmanagementsystem.lms.domain.repository

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.ApprovalRequestDto
import com.example.learningmanagementsystem.lms.data.dtos.ApproveStudentDto
import com.example.learningmanagementsystem.lms.data.dtos.CourseResponseDto
import com.example.learningmanagementsystem.lms.data.dtos.MakeCourseDto

interface TeacherCourseRepository {
    suspend fun makeCourse(makeCourseDto: MakeCourseDto): Result< Unit, DataError.Remote>
    suspend fun getMyCourses(): Result<List<CourseResponseDto>, DataError.Remote>
    suspend fun getEnrollmentRequest(courseId: Int): Result<List<ApprovalRequestDto>, DataError.Remote>
    suspend fun approveStudent(approveStudentDto: ApproveStudentDto): Result<Unit, DataError.Remote>
}