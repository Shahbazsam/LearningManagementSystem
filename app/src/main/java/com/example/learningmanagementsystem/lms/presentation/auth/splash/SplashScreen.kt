package com.example.learningmanagementsystem.lms.presentation.auth.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.learningmanagementsystem.R
import com.example.learningmanagementsystem.lms.presentation.auth.session.SessionState
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch


@Composable
fun SplashScreen(
    state: SessionState,
    onNavigateToStudent: () -> Unit,
    onNavigateToTeacher: () -> Unit,
    onNavigateToAdmin: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    val size = remember { Animatable(initialValue = 75.dp, Dp.VectorConverter) }

    var timerFinished by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        launch {
            while (isActive) {
                size.animateTo(
                    targetValue = 200.dp,
                    animationSpec = tween(durationMillis = 800, easing = LinearEasing)
                )
                size.animateTo(
                    targetValue = 150.dp,
                    animationSpec = tween(durationMillis = 800, easing = LinearEasing)
                )
            }
        }
        delay(2500L)
        timerFinished = true
    }

    LaunchedEffect(timerFinished) {
        if(timerFinished){
            when{
                state.isLoggedIn == null -> onNavigateToLogin()
                state.role == 0 -> onNavigateToStudent()
                state.role == 1 -> onNavigateToTeacher()
                state.role == 2 -> onNavigateToAdmin()
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.lms),
            contentDescription = null,
            colorFilter = ColorFilter.tint(Color.White),
            modifier = Modifier.size(size.value)
        )
    }

}