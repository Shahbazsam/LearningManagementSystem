package com.example.learningmanagementsystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.learningmanagementsystem.app.App
import com.example.learningmanagementsystem.core.presentation.Destinations
import com.example.learningmanagementsystem.core.presentation.FabSpec
import com.example.learningmanagementsystem.core.presentation.StudentBottomNavigationBar
import com.example.learningmanagementsystem.core.presentation.TeacherBottomNavigationBar
import com.example.learningmanagementsystem.lms.presentation.auth.session.SessionViewModel
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.LearningManagementSystemTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            val sessionViewModel: SessionViewModel = koinViewModel()
            val sessionState by sessionViewModel.state.collectAsStateWithLifecycle()

            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            var fabSpec by remember { mutableStateOf<FabSpec?>(null) }

            val isInStudentSection = currentDestination
                ?.hierarchy
                ?.any {
                    it.hasRoute(Destinations.StudentGraph::class) || it.hasRoute(Destinations.StudentMainScreenRoute::class)
                } == true

            val isInTeacherSection = currentDestination
                ?.hierarchy
                ?.any {
                    it.hasRoute(Destinations.TeacherGraph::class) || it.hasRoute(Destinations.TeacherMainScreenRoute::class)
                } == true

            LearningManagementSystemTheme {
                Scaffold(
                    containerColor = BackGround,
                    floatingActionButton = {
                        fabSpec?.let { spec ->
                            FloatingActionButton(
                                onClick = spec.onClick
                            ) {
                                Icon(
                                    imageVector = spec.icon,
                                    contentDescription = null
                                )
                            }
                        }
                    },
                    bottomBar = {
                        when{
                            isInStudentSection -> {
                                StudentBottomNavigationBar(navController)
                            }
                            isInTeacherSection -> {
                                TeacherBottomNavigationBar(navController)
                            }
                        }
                    }
                ) { innerPadding ->
                    App(
                        navController = navController,
                        sessionState = sessionState,
                        onSessionEvent = sessionViewModel::onEvent,
                        setFab = { fabSpec = it },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

