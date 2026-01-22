package com.example.learningmanagementsystem.lms.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverter


@Entity(tableName = "tests", indices = [Index("courseId")])
data class TestEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val courseId: Long,
    val title: String,
    val description: String,
    val durationMinutes: Int,
    val createdAtEpochMs: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "questions",
    foreignKeys = [
        ForeignKey(
            entity = TestEntity::class,
            parentColumns = ["id"],
            childColumns = ["testId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("testId")]
)
data class QuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val testId: Long,
    val text: String,
    val position: Int,
    val correctOptionIndex: Int
)

@Entity(
    tableName = "options",
    foreignKeys = [
        ForeignKey(
            entity = QuestionEntity::class,
            parentColumns = ["id"],
            childColumns = ["questionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("questionId")]
)
data class OptionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val questionId: Long,
    val text: String,
    val position: Int
)

enum class AttemptStatus { IN_PROGRESS, SUBMITTED, EXPIRED }

@Entity(
    tableName = "test_attempts",
    indices = [Index("courseId"), Index("testId")]
)
data class TestAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val courseId: Long,
    val testId: Long,

    val startedAtEpochMs: Long,
    val endsAtEpochMs: Long,

    val submittedAtEpochMs: Long? = null,
    val status: AttemptStatus = AttemptStatus.IN_PROGRESS,

    val score: Int? = null,
    val total: Int? = null
)

@Entity(
    tableName = "attempt_answers",
    primaryKeys = ["attemptId", "questionId"],
    foreignKeys = [
        ForeignKey(
            entity = TestAttemptEntity::class,
            parentColumns = ["id"],
            childColumns = ["attemptId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("attemptId"), Index("questionId")]
)
data class AttemptAnswerEntity(
    val attemptId: Long,
    val questionId: Long,
    val selectedOptionIndex: Int
)


class AttemptConverters {
    @TypeConverter
    fun toAttemptStatus(v: String): AttemptStatus = AttemptStatus.valueOf(v)
    @TypeConverter
    fun fromAttemptStatus(v: AttemptStatus): String = v.name
}


