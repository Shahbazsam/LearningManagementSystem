package com.example.learningmanagementsystem.lms.data.repository

import com.example.learningmanagementsystem.lms.data.local.QuestionInsert
import com.example.learningmanagementsystem.lms.data.local.TestDao
import com.example.learningmanagementsystem.lms.data.local.TestEntity
import com.example.learningmanagementsystem.lms.domain.repository.TeacherTestRepository

class TeacherTestRepositoryImpl(
    private val dao: TestDao
) : TeacherTestRepository {


    override suspend fun publishTest(
        courseId: Long,
        title: String,
        description: String,
        durationMinutes: Int,
        questions: List<QuestionInsert>
    ): Long {
        val test = TestEntity(
            courseId = courseId,
            title = title,
            description = description,
            durationMinutes = durationMinutes
        )
        return dao.insertFullTest(test, questions)
    }
}