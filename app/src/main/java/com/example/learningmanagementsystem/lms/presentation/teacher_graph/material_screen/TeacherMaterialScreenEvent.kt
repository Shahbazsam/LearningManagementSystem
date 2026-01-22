package com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen

import android.net.Uri

sealed interface TeacherMaterialScreenEvent {
    data class OnCourseChanged(val courseId: Int) : TeacherMaterialScreenEvent
    object Retry : TeacherMaterialScreenEvent
    data class OnMaterialDelete(val id: Int) : TeacherMaterialScreenEvent
    object OnCreatePost : TeacherMaterialScreenEvent

    data class OnTitleChanged(val title: String) : TeacherMaterialScreenEvent
    data class OnDescriptionChanged(val description: String) : TeacherMaterialScreenEvent
    data class OnTopicChanged(val topic: String) : TeacherMaterialScreenEvent
    data class OnFileChanged(val uri: Uri) : TeacherMaterialScreenEvent
    data class OnAttachmentUrlChanged(val url: String) : TeacherMaterialScreenEvent
}