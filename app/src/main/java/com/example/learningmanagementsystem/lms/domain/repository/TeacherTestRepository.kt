package com.example.learningmanagementsystem.lms.domain.repository

import com.example.learningmanagementsystem.lms.data.local.QuestionInsert


interface TeacherTestRepository {
    suspend fun publishTest(
        courseId: Long,
        title: String,
        description: String,
        durationMinutes: Int,
        questions: List<QuestionInsert>
    ): Long
}