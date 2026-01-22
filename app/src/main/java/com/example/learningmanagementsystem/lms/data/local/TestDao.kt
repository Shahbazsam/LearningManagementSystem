package com.example.learningmanagementsystem.lms.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow


data class TestListItem(
    val id: Long,
    val courseId: Long,
    val title: String,
    val description: String,
    val durationMinutes: Int,
    val createdAtEpochMs: Long
)

@Dao
interface TestDao {
    @Insert
    suspend fun insertTest(test: TestEntity): Long
    @Insert suspend fun insertQuestion(q: QuestionEntity): Long
    @Insert suspend fun insertOptions(opts: List<OptionEntity>)

    @Transaction
    suspend fun insertFullTest(
        test: TestEntity,
        questions: List<QuestionInsert>
    ): Long {
        val testId = insertTest(test)
        for ((qIndex, q) in questions.withIndex()) {
            val qId = insertQuestion(
                QuestionEntity(
                    testId = testId,
                    text = q.text,
                    position = qIndex,
                    correctOptionIndex = q.correctOptionIndex
                )
            )
            val opts = q.options.mapIndexed { optIndex, text ->
                OptionEntity(questionId = qId, text = text, position = optIndex)
            }
            insertOptions(opts)
        }
        return testId
    }
    @Query("""
        SELECT id, courseId, title, description, durationMinutes, createdAtEpochMs
        FROM tests
        WHERE courseId = :courseId
        ORDER BY createdAtEpochMs DESC
    """)
    fun observeTestsForCourse(courseId: Long): Flow<List<TestListItem>>

    // Load full test content
    @Query("SELECT * FROM tests WHERE id = :testId")
    suspend fun getTest(testId: Long): TestEntity?

    @Query("SELECT * FROM questions WHERE testId = :testId ORDER BY position ASC, id ASC")
    suspend fun getQuestions(testId: Long): List<QuestionEntity>

    @Query("SELECT * FROM options WHERE questionId = :questionId ORDER BY position ASC, id ASC")
    suspend fun getOptions(questionId: Long): List<OptionEntity>

    // ===== attempts =====
    @Insert
    suspend fun insertAttempt(attempt: TestAttemptEntity): Long

    @Query("SELECT * FROM test_attempts WHERE id = :attemptId")
    suspend fun getAttempt(attemptId: Long): TestAttemptEntity?

    @Query("""
        SELECT * FROM test_attempts 
        WHERE courseId = :courseId
        ORDER BY startedAtEpochMs DESC
    """)
    fun observeAttemptHistory(courseId: Long): Flow<List<TestAttemptEntity>>

    @Query("""
        SELECT * FROM test_attempts
        WHERE testId = :testId
        ORDER BY startedAtEpochMs DESC
        LIMIT 1
    """)
    suspend fun getLatestAttemptForTest(testId: Long): TestAttemptEntity?

    @Query("""
        UPDATE test_attempts
        SET status = :status, submittedAtEpochMs = :submittedAtEpochMs, score = :score, total = :total
        WHERE id = :attemptId
    """)
    suspend fun finalizeAttempt(
        attemptId: Long,
        status: AttemptStatus,
        submittedAtEpochMs: Long,
        score: Int,
        total: Int
    )

    // ===== answers =====
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAnswer(answer: AttemptAnswerEntity)

    @Query("SELECT * FROM attempt_answers WHERE attemptId = :attemptId")
    suspend fun getAnswers(attemptId: Long): List<AttemptAnswerEntity>


}

data class QuestionInsert(
    val text: String,
    val options: List<String>,
    val correctOptionIndex: Int
)