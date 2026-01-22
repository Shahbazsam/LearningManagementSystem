package com.example.learningmanagementsystem.lms.domain.repository

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.dtos.student.GetMaterialsRequestDto
import com.example.learningmanagementsystem.lms.data.dtos.teacher.CreatePostRequestDto

interface TeacherMaterialRepository {
    suspend fun createPost(createPostRequestDto: CreatePostRequestDto): Result<Unit, DataError.Remote>
    suspend fun getMaterials(courseId: Int): Result<List<GetMaterialsRequestDto>, DataError.Remote>
    suspend fun deleteMaterial(id: Int): Result<Unit, DataError.Remote>
}