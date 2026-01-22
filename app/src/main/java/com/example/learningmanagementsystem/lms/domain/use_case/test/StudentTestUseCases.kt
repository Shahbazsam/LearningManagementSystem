package com.example.learningmanagementsystem.lms.domain.use_case.test

import com.example.learningmanagementsystem.lms.domain.repository.StudentTestRepository

class ObserveCourseTests(private val repo: StudentTestRepository) {
    operator fun invoke(courseId: Long) = repo.observeCourseTests(courseId)
}
class ObserveAttemptHistory(private val repo: StudentTestRepository) {
    operator fun invoke(courseId: Long) = repo.observeHistory(courseId)
}
class StartAttempt(private val repo: StudentTestRepository) {
    suspend operator fun invoke(courseId: Long, testId: Long, now: Long) =
        repo.startAttempt(courseId, testId, now)
}
class LoadAttemptSession(private val repo: StudentTestRepository) {
    suspend operator fun invoke(attemptId: Long) = repo.loadSession(attemptId)
}
class SaveAttemptAnswer(private val repo: StudentTestRepository) {
    suspend operator fun invoke(attemptId: Long, questionId: Long, idx: Int) =
        repo.saveAnswer(attemptId, questionId, idx)
}
class SubmitAttempt(private val repo: StudentTestRepository) {
    suspend operator fun invoke(attemptId: Long, now: Long, expired: Boolean) =
        repo.submitAttempt(attemptId, now, expired)
}
