package com.example.learningmanagementsystem.lms.data.repository

import com.example.learningmanagementsystem.lms.data.local.AttemptAnswerEntity
import com.example.learningmanagementsystem.lms.data.local.AttemptStatus
import com.example.learningmanagementsystem.lms.data.local.TestAttemptEntity
import com.example.learningmanagementsystem.lms.data.local.TestDao
import com.example.learningmanagementsystem.lms.data.local.TestListItem
import com.example.learningmanagementsystem.lms.domain.repository.AttemptSession
import com.example.learningmanagementsystem.lms.domain.repository.StudentTestRepository
import kotlinx.coroutines.flow.Flow

class StudentTestRepositoryImpl(
    private val dao: TestDao
): StudentTestRepository {
    override fun observeCourseTests(courseId: Long): Flow<List<TestListItem>> = dao.observeTestsForCourse(courseId)
    override fun observeHistory(courseId: Long): Flow<List<TestAttemptEntity>> = dao.observeAttemptHistory(courseId)

    override suspend fun startAttempt(
        courseId: Long,
        testId: Long,
        nowEpochMs: Long
    ): Long {
        val test = dao.getTest(testId) ?: error("Test not found")
        val endsAt = nowEpochMs + test.durationMinutes * 60_000L
        return dao.insertAttempt(
            TestAttemptEntity(
                courseId = courseId,
                testId = testId,
                startedAtEpochMs = nowEpochMs,
                endsAtEpochMs = endsAt,
                status = AttemptStatus.IN_PROGRESS
            )
        )
    }

    override suspend fun loadSession(attemptId: Long): AttemptSession {
        val attempt = dao.getAttempt(attemptId) ?: error("Attempt not found")
        val test = dao.getTest(attempt.testId) ?: error("Test not found")
        val questions = dao.getQuestions(test.id)
        val optionsByQ = buildMap {
            for (q in questions) put(q.id, dao.getOptions(q.id))
        }
        val answers = dao.getAnswers(attemptId).associate { it.questionId to it.selectedOptionIndex }

        return AttemptSession(
            attempt = attempt,
            test = test,
            questions = questions,
            optionsByQuestionId = optionsByQ,
            answersByQuestionId = answers
        )
    }

    override suspend fun saveAnswer(
        attemptId: Long,
        questionId: Long,
        selectedOptionIndex: Int
    ) {
        dao.upsertAnswer(AttemptAnswerEntity(attemptId, questionId, selectedOptionIndex))
    }

    override suspend fun submitAttempt(
        attemptId: Long,
        nowEpochMs: Long,
        asExpired: Boolean
    ): Pair<Int, Int> {
        val session = loadSession(attemptId)
        val questions = session.questions
        val answers = session.answersByQuestionId

        val total = questions.size
        var score = 0
        for (q in questions) {
            val selected = answers[q.id]
            if (selected != null && selected == q.correctOptionIndex) score++
        }

        val status = if (asExpired) AttemptStatus.EXPIRED else AttemptStatus.SUBMITTED
        dao.finalizeAttempt(
            attemptId = attemptId,
            status = status,
            submittedAtEpochMs = nowEpochMs,
            score = score,
            total = total
        )
        return score to total
    }
}