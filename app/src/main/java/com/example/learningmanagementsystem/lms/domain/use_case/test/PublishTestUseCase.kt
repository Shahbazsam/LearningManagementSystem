package com.example.learningmanagementsystem.lms.domain.use_case.test

import com.example.learningmanagementsystem.lms.data.local.QuestionInsert
import com.example.learningmanagementsystem.lms.domain.repository.TeacherTestRepository

class PublishTestUseCase(private val repo: TeacherTestRepository) {
    suspend operator fun invoke(
        courseId: Long,
        title: String,
        description: String,
        durationMinutes: Int,
        questions: List<QuestionInsert>
    ): Long = repo.publishTest(courseId, title, description, durationMinutes, questions)
}