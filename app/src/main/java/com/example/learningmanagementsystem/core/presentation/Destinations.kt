package com.example.learningmanagementsystem.core.presentation

import com.example.learningmanagementsystem.lms.domain.model.admin.PendingCourseResponseModel
import kotlinx.serialization.Serializable


interface Destinations {

    @Serializable
    object SplashScreenRoute : Destinations

    @Serializable
    object LoginScreenRoute : Destinations

    @Serializable
    object SignUpScreenRoute : Destinations


    //Student Destinations
    @Serializable
    object StudentGraph : Destinations

    @Serializable
    object StudentMainScreenRoute : Destinations

    @Serializable
    data class StudentMaterialGraph(
        val courseId: Int
    ) : Destinations

    @Serializable
    object StudentMaterialScreenRoute : Destinations

    @Serializable
    object StudentMaterialDetailScreenRoute : Destinations


    //Teacher Destinations
    @Serializable
    object TeacherGraph : Destinations

    @Serializable
    object TeacherMainScreenRoute : Destinations

    @Serializable
    data class ViewApprovalRequestScreenRoute(
        val courseId: Int
    ) : Destinations


    @Serializable
    data class TeacherMaterialScreenRoute(
        val courseId: Int
    )  : Destinations


    // Admin Destinations
    @Serializable
    object AdminGraph : Destinations

    @Serializable
    object AdminPendingApprovalScreen : Destinations

    @Serializable
    data class AdminPendingApprovalDetailScreen(
        val pendingCourseResponseModel: PendingCourseResponseModel
    ) : Destinations

    //Chat Destinations
    @Serializable
    object ChatGraph : Destinations

    @Serializable
    object ChatRoomScreenRoute : Destinations

    @Serializable
    data class ChatScreenRoute(
        val chatId : Int
    ) : Destinations


    //TEST DESTINATION

    @Serializable
    data class StudentTestGraph(val courseId: Int) : Destinations

    @Serializable
    object StudentTestListRoute : Destinations

    @Serializable
    data class StudentAttemptTestRoute(val attemptId: Long) : Destinations

    @Serializable
    object StudentTestHistoryRoute : Destinations

    // Teacher Tests
    @Serializable
    data class TeacherTestGraph(val courseId: Int) : Destinations

    @Serializable
    object TeacherCreateTestRoute : Destinations
}