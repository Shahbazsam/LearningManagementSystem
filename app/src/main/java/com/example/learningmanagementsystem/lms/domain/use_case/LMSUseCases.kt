package com.example.learningmanagementsystem.lms.domain.use_case

import com.example.learningmanagementsystem.lms.domain.use_case.admin.ApproveOrRejectUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.admin.DeleteCourseUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.admin.GetAllCoursesUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.admin.GetPendingCoursesUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.auth.LoginUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.auth.RegisterUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.chat.GetChatUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.chat.GetMyChatRooms
import com.example.learningmanagementsystem.lms.domain.use_case.chat.SendChatUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.student.GetCourseUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.student.GetMaterialsUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.student.JoinCourseUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.student.MarkAsReadUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.teacher.ApproveStudentUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.teacher.CreateCourseUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.teacher.CreatePostUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.teacher.DeleteMaterialUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.teacher.GetEnrollmentRequestUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.teacher.GetMaterialsForTeacherUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.teacher.GetMyCoursesUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.test.LoadAttemptSession
import com.example.learningmanagementsystem.lms.domain.use_case.test.ObserveAttemptHistory
import com.example.learningmanagementsystem.lms.domain.use_case.test.ObserveCourseTests
import com.example.learningmanagementsystem.lms.domain.use_case.test.PublishTestUseCase
import com.example.learningmanagementsystem.lms.domain.use_case.test.SaveAttemptAnswer
import com.example.learningmanagementsystem.lms.domain.use_case.test.StartAttempt
import com.example.learningmanagementsystem.lms.domain.use_case.test.SubmitAttempt

data class LMSUseCases(
    val registerUseCase: RegisterUseCase,
    val loginUseCase: LoginUseCase,
    val getCourseUseCase: GetCourseUseCase,
    val joinCourseUseCase: JoinCourseUseCase,
    val getMyCoursesUseCase: GetMyCoursesUseCase,
    val createCourseUseCase: CreateCourseUseCase,
    val getEnrollmentRequestUseCase: GetEnrollmentRequestUseCase,
    val approveStudentUseCase: ApproveStudentUseCase,
    val approveOrRejectUseCase: ApproveOrRejectUseCase,
    val deleteCourseUseCase: DeleteCourseUseCase,
    val getAllCoursesUseCase: GetAllCoursesUseCase,
    val getPendingCoursesUseCase: GetPendingCoursesUseCase,
    val markAsReadUseCase: MarkAsReadUseCase,
    val getMaterialsUseCase: GetMaterialsUseCase,
    val getMaterialsForTeacherUseCase: GetMaterialsForTeacherUseCase,
    val deleteMaterialUseCase: DeleteMaterialUseCase,
    val createPostUseCase: CreatePostUseCase,
    val getChatUseCase: GetChatUseCase,
    val sendChatUseCase: SendChatUseCase,
    val getMyChatRooms: GetMyChatRooms,
    val publishTestUseCase: PublishTestUseCase,
    val observeCourseTests: ObserveCourseTests,
    val observeAttemptHistory: ObserveAttemptHistory,
    val startAttempt: StartAttempt,
    val loadAttemptSession: LoadAttemptSession,
    val saveAttemptAnswer: SaveAttemptAnswer,
    val submitAttempt: SubmitAttempt
    )