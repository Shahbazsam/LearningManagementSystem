package com.example.learningmanagementsystem.lms.domain.repository

import com.example.learningmanagementsystem.lms.data.local.OptionEntity
import com.example.learningmanagementsystem.lms.data.local.QuestionEntity
import com.example.learningmanagementsystem.lms.data.local.TestAttemptEntity
import com.example.learningmanagementsystem.lms.data.local.TestEntity
import com.example.learningmanagementsystem.lms.data.local.TestListItem
import kotlinx.coroutines.flow.Flow

data class AttemptSession(
    val attempt: TestAttemptEntity,
    val test: TestEntity,
    val questions: List<QuestionEntity>,
    val optionsByQuestionId: Map<Long, List<OptionEntity>>,
    val answersByQuestionId: Map<Long, Int> // selectedOptionIndex
)

interface StudentTestRepository {
    fun observeCourseTests(courseId: Long): Flow<List<TestListItem>>
    fun observeHistory(courseId: Long): Flow<List<TestAttemptEntity>>

    suspend fun startAttempt(courseId: Long, testId: Long, nowEpochMs: Long): Long
    suspend fun loadSession(attemptId: Long): AttemptSession

    suspend fun saveAnswer(attemptId: Long, questionId: Long, selectedOptionIndex: Int)
    suspend fun submitAttempt(attemptId: Long, nowEpochMs: Long, asExpired: Boolean = false): Pair<Int, Int> // score,total
}