package com.example.learningmanagementsystem.di

import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences
import androidx.room.Room
import com.example.learningmanagementsystem.core.auth.SharedPrefTokenProvider
import com.example.learningmanagementsystem.core.auth.TokenProvider
import com.example.learningmanagementsystem.core.data.HttpClientFactory
import com.example.learningmanagementsystem.core.domain.FileReader
import com.example.learningmanagementsystem.core.domain.validation.ValidateDescription
import com.example.learningmanagementsystem.core.domain.validation.ValidateEmail
import com.example.learningmanagementsystem.core.domain.validation.ValidatePassword
import com.example.learningmanagementsystem.core.domain.validation.ValidateRepeatedPassword
import com.example.learningmanagementsystem.core.domain.validation.ValidateTitle
import com.example.learningmanagementsystem.core.domain.validation.ValidateTopic
import com.example.learningmanagementsystem.lms.data.local.TestDataBase
import com.example.learningmanagementsystem.lms.data.repository.AdminRepositoryImpl
import com.example.learningmanagementsystem.lms.data.repository.AuthRepositoryImpl
import com.example.learningmanagementsystem.lms.data.repository.ChatRepositoryImpl
import com.example.learningmanagementsystem.lms.data.repository.StudentCourseRepositoryImpl
import com.example.learningmanagementsystem.lms.data.repository.StudentMaterialsRepositoryImpl
import com.example.learningmanagementsystem.lms.data.repository.StudentTestRepositoryImpl
import com.example.learningmanagementsystem.lms.data.repository.TeacherCourseRepositoryImpl
import com.example.learningmanagementsystem.lms.data.repository.TeacherMaterialRepositoryImpl
import com.example.learningmanagementsystem.lms.data.repository.TeacherTestRepositoryImpl
import com.example.learningmanagementsystem.lms.domain.repository.AdminRepository
import com.example.learningmanagementsystem.lms.domain.repository.AuthRepository
import com.example.learningmanagementsystem.lms.domain.repository.ChatRepository
import com.example.learningmanagementsystem.lms.domain.repository.StudentCourseRepository
import com.example.learningmanagementsystem.lms.domain.repository.StudentMaterialsRepository
import com.example.learningmanagementsystem.lms.domain.repository.StudentTestRepository
import com.example.learningmanagementsystem.lms.domain.repository.TeacherCourseRepository
import com.example.learningmanagementsystem.lms.domain.repository.TeacherMaterialRepository
import com.example.learningmanagementsystem.lms.domain.repository.TeacherTestRepository
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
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
import com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval.PendingApprovalScreenViewModel
import com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval_detail.PendingApprovalDetailViewModel
import com.example.learningmanagementsystem.lms.presentation.auth.login.LoginViewModel
import com.example.learningmanagementsystem.lms.presentation.auth.register.RegisterViewModel
import com.example.learningmanagementsystem.lms.presentation.auth.session.SessionViewModel
import com.example.learningmanagementsystem.lms.presentation.chat.chat_room.ChatRoomViewModel
import com.example.learningmanagementsystem.lms.presentation.chat.chat_screen.ChatScreenViewModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen.MaterialDetailScreenViewModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen.MaterialsScreenViewModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.sharedViewModel.MaterialScreenSharedViewModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.StudentMainScreenViewModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.test.AttemptTestViewModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.test.CourseTestsViewModel
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.TeacherMaterialScreenViewModel
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen.TeacherMainScreenViewModel
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.view_approval_request.ApprovalRequestViewModel
import com.example.learningmanagementsystem.lms.presentation.test.CreateTestViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    //DataBase
    single{
        Room.databaseBuilder(
            androidContext(),
            TestDataBase::class.java,
            "test_db"
        )
            .fallbackToDestructiveMigration(true)
            .build()
    }
    single {
        get<TestDataBase>().testDao()
    }

    //Shared Preferences
    single<SharedPreferences> {
        androidContext().getSharedPreferences("prefs", MODE_PRIVATE)
    }

    //Token Provider
    single<TokenProvider> { SharedPrefTokenProvider(get()) }

    //HttpClient
    single { HttpClientFactory.create(get()) }

    //Validation
    single { ValidateEmail() }
    single { ValidatePassword() }
    single { ValidateRepeatedPassword() }
    single { ValidateTitle() }
    single { ValidateTopic() }
    single { ValidateDescription() }

    //FileReader
    single { FileReader(androidContext()) }


    //Repository
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    single<StudentCourseRepository> { StudentCourseRepositoryImpl(get()) }
    single<TeacherCourseRepository> { TeacherCourseRepositoryImpl(get()) }
    single<AdminRepository> { AdminRepositoryImpl(get()) }
    single<StudentMaterialsRepository> { StudentMaterialsRepositoryImpl(get()) }
    single<TeacherMaterialRepository> { TeacherMaterialRepositoryImpl(get()) }
    single<ChatRepository>{ ChatRepositoryImpl(get()) }
    single<TeacherTestRepository>{ TeacherTestRepositoryImpl(get()) }
    single<StudentTestRepository> { StudentTestRepositoryImpl(get()) }


    //UseCase
    single {
        LMSUseCases(
            registerUseCase = RegisterUseCase(get()),
            loginUseCase = LoginUseCase(get()),
            getCourseUseCase = GetCourseUseCase(get()),
            joinCourseUseCase = JoinCourseUseCase(get()),
            getMyCoursesUseCase = GetMyCoursesUseCase(get()),
            createCourseUseCase = CreateCourseUseCase(get()),
            getEnrollmentRequestUseCase = GetEnrollmentRequestUseCase(get()),
            approveStudentUseCase = ApproveStudentUseCase(get()),
            approveOrRejectUseCase = ApproveOrRejectUseCase(get()),
            deleteCourseUseCase = DeleteCourseUseCase(get()),
            getAllCoursesUseCase = GetAllCoursesUseCase(get()),
            getPendingCoursesUseCase = GetPendingCoursesUseCase(get()),
            markAsReadUseCase = MarkAsReadUseCase(get()),
            getMaterialsUseCase = GetMaterialsUseCase(get()),
            getMaterialsForTeacherUseCase = GetMaterialsForTeacherUseCase(get()),
            deleteMaterialUseCase = DeleteMaterialUseCase(get()),
            createPostUseCase = CreatePostUseCase(get(), get()),
            getChatUseCase = GetChatUseCase(get()),
            sendChatUseCase = SendChatUseCase(get()),
            getMyChatRooms = GetMyChatRooms(get()),
            publishTestUseCase = PublishTestUseCase(get()),
            observeCourseTests = ObserveCourseTests(get()),
            observeAttemptHistory = ObserveAttemptHistory(get()),
            startAttempt = StartAttempt(get()),
            loadAttemptSession = LoadAttemptSession(get()),
            saveAttemptAnswer = SaveAttemptAnswer(get()),
            submitAttempt = SubmitAttempt(get())
        )
    }

    //ViewModels
    viewModelOf(::LoginViewModel)
    viewModelOf(::RegisterViewModel)
    viewModelOf(::SessionViewModel)
    viewModelOf(::StudentMainScreenViewModel)
    viewModelOf(::TeacherMainScreenViewModel)
    viewModelOf(::ApprovalRequestViewModel)
    viewModelOf(::PendingApprovalScreenViewModel)
    viewModelOf(::PendingApprovalDetailViewModel)
    viewModelOf(::ChatRoomViewModel)
    viewModelOf(::ChatScreenViewModel)
    viewModelOf(::MaterialsScreenViewModel)
    viewModelOf(::MaterialDetailScreenViewModel)
    viewModelOf(::MaterialScreenSharedViewModel)
    viewModelOf(::TeacherMaterialScreenViewModel)
    viewModelOf(::AttemptTestViewModel)
    viewModelOf(::CourseTestsViewModel)
    viewModelOf(::CreateTestViewModel)



}