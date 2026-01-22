package com.example.learningmanagementsystem.lms.presentation.student_graph.test

import com.example.learningmanagementsystem.lms.data.local.OptionEntity
import com.example.learningmanagementsystem.lms.data.local.QuestionEntity

data class AttemptState(
    val isLoading: Boolean = true,
    val isLocked: Boolean = false,
    val attemptId: Long? = null,

    val title: String = "",
    val durationMinutes: Int = 0,
    val endsAtEpochMs: Long = 0L,

    val questions: List<QuestionEntity> = emptyList(),
    val optionsByQuestionId: Map<Long, List<OptionEntity>> = emptyMap(),
    val selectedByQuestionId: Map<Long, Int> = emptyMap(),

    val remainingSeconds: Long = 0,
    val score: Int? = null,
    val total: Int? = null
)