package com.example.learningmanagementsystem.lms.presentation.student_graph.test

import com.example.learningmanagementsystem.lms.data.local.TestAttemptEntity
import com.example.learningmanagementsystem.lms.data.local.TestListItem

data class CourseTestsState(
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val courseId: Long? = null,
    val tests: List<TestListItem> = emptyList(),
    val history: List<TestAttemptEntity> = emptyList()
)