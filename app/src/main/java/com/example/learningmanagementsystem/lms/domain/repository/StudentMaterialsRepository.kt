package com.example.learningmanagementsystem.lms.domain.repository

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.student.GetMaterialsRequestDto
import com.example.learningmanagementsystem.lms.data.dtos.student.MarkAsReadResponseDto

interface StudentMaterialsRepository {
    suspend fun getMaterials(courseId : Int) : Result<List<GetMaterialsRequestDto> , DataError.Remote>
    suspend fun markAsRead(markAsReadResponseDto: MarkAsReadResponseDto) : Result<Unit , DataError.Remote>
}