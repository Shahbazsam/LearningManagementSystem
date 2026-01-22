package com.example.learningmanagementsystem.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.example.learningmanagementsystem.core.presentation.CustomNavType
import com.example.learningmanagementsystem.core.presentation.Destinations
import com.example.learningmanagementsystem.core.presentation.FabSpec
import com.example.learningmanagementsystem.lms.domain.model.admin.PendingCourseResponseModel
import com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval.PendingApprovalScreenRoot
import com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval_detail.PendingApprovalDetailScreenRoot
import com.example.learningmanagementsystem.lms.presentation.auth.login.LoginScreenRoot
import com.example.learningmanagementsystem.lms.presentation.auth.register.RegisterScreenRoot
import com.example.learningmanagementsystem.lms.presentation.auth.session.SessionEvent
import com.example.learningmanagementsystem.lms.presentation.auth.session.SessionState
import com.example.learningmanagementsystem.lms.presentation.auth.splash.SplashScreen
import com.example.learningmanagementsystem.lms.presentation.chat.chat_room.ChatRoomScreenRoot
import com.example.learningmanagementsystem.lms.presentation.chat.chat_screen.ChatScreenRoot
import com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen.MaterialDetailScreenEvent
import com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen.MaterialDetailScreenRoot
import com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen.MaterialDetailScreenViewModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen.MaterialScreenRoot
import com.example.learningmanagementsystem.lms.presentation.student_graph.sharedViewModel.MaterialScreenSharedViewModel
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.StudentMainScreenRoot
import com.example.learningmanagementsystem.lms.presentation.student_graph.test.AttemptTestScreenRoot
import com.example.learningmanagementsystem.lms.presentation.student_graph.test.CourseTestsScreenRoot
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.TeacherMaterialScreenRoot
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen.TeacherMainScreenRoot
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.view_approval_request.ApprovalRequestScreenRoot
import com.example.learningmanagementsystem.lms.presentation.test.CreateTestScreenRoot
import org.koin.androidx.compose.koinViewModel
import kotlin.reflect.typeOf

@Composable
fun App(
    navController: NavHostController,
    sessionState: SessionState,
    onSessionEvent: (SessionEvent) -> Unit,
    setFab: (FabSpec?) -> Unit,
    modifier: Modifier = Modifier
) {
    val canSwitchRole = sessionState.canStudy == true && sessionState.canTeach == true
    NavHost(
        navController = navController,
        startDestination = Destinations.SplashScreenRoute,
        modifier = modifier
    ) {
        composable<Destinations.SplashScreenRoute> {
            SplashScreen(
                state = sessionState,
                onNavigateToLogin = {
                    navController.navigate(Destinations.LoginScreenRoute) {
                        popUpTo(Destinations.SplashScreenRoute) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToStudent = {
                    navController.navigate(Destinations.StudentGraph) {
                        popUpTo(Destinations.SplashScreenRoute) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToTeacher = {
                    navController.navigate(Destinations.TeacherGraph) {
                        popUpTo(Destinations.SplashScreenRoute) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToAdmin = {
                    navController.navigate(Destinations.AdminGraph) {
                        popUpTo(Destinations.SplashScreenRoute) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable<Destinations.LoginScreenRoute> {
            LoginScreenRoot(
                onSessionEvent = onSessionEvent,
                onNavigateToTeacher = {
                    navController.navigate(Destinations.TeacherGraph) {
                        popUpTo(Destinations.LoginScreenRoute) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToStudent = {
                    navController.navigate(Destinations.StudentGraph) {
                        popUpTo(Destinations.LoginScreenRoute) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToSignUp = {
                    navController.navigate(Destinations.SignUpScreenRoute) {
                        popUpTo(Destinations.LoginScreenRoute) {
                            inclusive = false
                        }
                    }
                },
                onNavigateToAdmin = {
                    navController.navigate(Destinations.AdminGraph) {
                        popUpTo(Destinations.LoginScreenRoute) {
                            inclusive = false
                        }
                    }
                }
            )
        }
        composable<Destinations.SignUpScreenRoute> {
            RegisterScreenRoot(
                onNavigateToStudent = {
                    navController.navigate(Destinations.StudentGraph) {
                        popUpTo(Destinations.LoginScreenRoute) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToTeacher = {
                    navController.navigate(Destinations.TeacherGraph) {
                        popUpTo(Destinations.LoginScreenRoute) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Destinations.LoginScreenRoute) {
                        popUpTo(Destinations.SignUpScreenRoute) {
                            inclusive = false
                        }
                    }
                }
            )
        }

        //STUDENT GRAPH
        navigation<Destinations.StudentGraph>(
            startDestination = Destinations.StudentMainScreenRoute
        ) {
            composable<Destinations.StudentMainScreenRoute> {
                StudentMainScreenRoot(
                    onCourseClick = { id ->
                        navController.navigate(Destinations.StudentMaterialGraph(id))
                    },
                    canSwitchRole = canSwitchRole,
                    onSwitchToTeacher = {
                        navController.navigate(Destinations.TeacherGraph) {
                            popUpTo(Destinations.StudentGraph) {
                                inclusive = true
                            }
                        }
                    },
                    setFab = setFab
                )
            }
            navigation<Destinations.StudentMaterialGraph>(
                startDestination = Destinations.StudentMaterialScreenRoute
            ) {
                composable<Destinations.StudentMaterialScreenRoute> { entry ->
                    val parentEntry = remember(entry) {
                        navController.getBackStackEntry<Destinations.StudentMaterialGraph>()
                    }
                    val sharedViewModel =
                        entry.sharedKoinViewModel<MaterialScreenSharedViewModel>(navController)
                    LaunchedEffect(true) {
                        sharedViewModel.onSelectChange(null)
                    }
                    val args = parentEntry.toRoute<Destinations.StudentMaterialGraph>()
                    MaterialScreenRoot(
                        courseId = args.courseId,
                        onMaterialClick = { material ->
                            sharedViewModel.onSelectChange(material)
                            navController.navigate(Destinations.StudentMaterialDetailScreenRoute)
                        },
                        onTestsClick = {
                            navController.navigate(Destinations.StudentTestGraph(args.courseId))
                        }
                    )
                }
                composable<Destinations.StudentMaterialDetailScreenRoute> {
                    val sharedViewModel =
                        it.sharedKoinViewModel<MaterialScreenSharedViewModel>(navController)
                    val viewmodel = koinViewModel<MaterialDetailScreenViewModel>()
                    val material by sharedViewModel.state.collectAsStateWithLifecycle()

                    LaunchedEffect(material) {
                        material?.let {
                            viewmodel.onEvent(MaterialDetailScreenEvent.OnMaterialChange(it))
                        }
                    }
                    MaterialDetailScreenRoot(
                        viewModel = viewmodel
                    )
                }
            }
            navigation<Destinations.StudentTestGraph>(
                startDestination = Destinations.StudentTestListRoute
            ) {
                composable<Destinations.StudentTestListRoute> { entry ->
                    val args = entry.toRoute<Destinations.StudentTestGraph>()

                    CourseTestsScreenRoot(
                        courseId = args.courseId.toLong(),
                        viewModel = koinViewModel(),
                        onBack = { navController.popBackStack() },
                        onAttempt = { attemptId ->
                            navController.navigate(Destinations.StudentAttemptTestRoute(attemptId))
                        }
                    )
                }
                composable<Destinations.StudentAttemptTestRoute> { entry ->
                    val args = entry.toRoute<Destinations.StudentAttemptTestRoute>()
                    AttemptTestScreenRoot(
                        attemptId = args.attemptId,
                        viewModel = koinViewModel(),
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
        // TEACHER GRAPH
        navigation<Destinations.TeacherGraph>(
            startDestination = Destinations.TeacherMainScreenRoute
        ) {
            composable<Destinations.TeacherMainScreenRoute> {
                TeacherMainScreenRoot(
                    onViewRequest = { id ->
                        navController.navigate(
                            Destinations.ViewApprovalRequestScreenRoute(courseId = id)
                        )
                    },
                    onCourseClick = { id ->
                        navController.navigate(Destinations.TeacherMaterialScreenRoute(courseId = id))
                    },
                    canSwitchRole = canSwitchRole,
                    onSwitchToStudent = {
                        navController.navigate(Destinations.StudentGraph) {
                            popUpTo(Destinations.TeacherMainScreenRoute) {
                                inclusive = true
                            }
                        }
                    },
                    setFab = setFab
                )
            }
            composable<Destinations.ViewApprovalRequestScreenRoute> {
                ApprovalRequestScreenRoot()
            }
            composable<Destinations.TeacherMaterialScreenRoute> {
                val args = it.toRoute<Destinations.TeacherMaterialScreenRoute>()
                TeacherMaterialScreenRoot(
                    courseId = args.courseId,
                    onMaterialClick = {},
                    onCreateTestClick = {
                        navController.navigate(Destinations.TeacherTestGraph(args.courseId))
                    }
                )
            }
            navigation<Destinations.TeacherTestGraph>(
                startDestination = Destinations.TeacherCreateTestRoute
            ) {
                composable<Destinations.TeacherCreateTestRoute> { entry ->
                    val args = entry.toRoute<Destinations.TeacherTestGraph>()

                    CreateTestScreenRoot(
                        courseId = args.courseId.toLong(),
                        viewModel = koinViewModel(),
                        onBack = { navController.popBackStack() },
                        onPublished = { _ ->
                            navController.popBackStack()
                        }
                    )
                }
            }

        }
        //CHAT GRAPH
        navigation<Destinations.ChatGraph>(
            startDestination = Destinations.ChatRoomScreenRoute
        ){
            composable <Destinations.ChatRoomScreenRoute>{
                ChatRoomScreenRoot(
                    onChatRoomClick = { id ->
                        navController.navigate(Destinations.ChatScreenRoute(id))
                    }
                )
            }
            composable <Destinations.ChatScreenRoute>{
                val args = it.toRoute<Destinations.ChatScreenRoute>()
                ChatScreenRoot(
                    chatRoomId = args.chatId
                )
            }
        }
        //ADMIN GRAPH
        navigation<Destinations.AdminGraph>(
            startDestination = Destinations.AdminPendingApprovalScreen
        ){
            composable<Destinations.AdminPendingApprovalScreen>{
                PendingApprovalScreenRoot(
                    onRequestClick = {
                        navController.navigate(Destinations.AdminPendingApprovalDetailScreen(it))
                    }
                )
            }

            composable<Destinations.AdminPendingApprovalDetailScreen>(
                typeMap = mapOf(
                    typeOf<PendingCourseResponseModel>() to CustomNavType.orderType
                )
            ){
                val args = it.toRoute<Destinations.AdminPendingApprovalDetailScreen>()

                PendingApprovalDetailScreenRoot(
                    pendingCourse = args.pendingCourseResponseModel,
                    onBack = { navController.popBackStack() }
                )
            }

        }
    }

}


@Composable
private inline fun <reified T : ViewModel> NavBackStackEntry.sharedKoinViewModel(
    navController: NavController
): T {
    val navGraphRoute = destination.parent?.route ?: return koinViewModel<T>()
    val parentEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return koinViewModel(
        viewModelStoreOwner = parentEntry
    )
}