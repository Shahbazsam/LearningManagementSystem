package com.example.learningmanagementsystem.lms.presentation.auth.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.learningmanagementsystem.lms.presentation.auth.session.SessionEvent
import com.example.learningmanagementsystem.ui.components.CustomButton
import com.example.learningmanagementsystem.ui.components.CustomTextField
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.PrimaryBlue
import com.example.learningmanagementsystem.ui.theme.TextPrimary
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginScreenRoot(
    viewModel: LoginViewModel = koinViewModel(),
    onSessionEvent: (SessionEvent) -> Unit,
    onNavigateToSignUp: () -> Unit,
    onNavigateToStudent: () -> Unit,
    onNavigateToTeacher: () -> Unit,
    onNavigateToAdmin:() -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.responseEvents.collect { event ->
            when(event){
                is LoginResponseEvents.ErrorMessage -> makeToast(context , event.message)
                LoginResponseEvents.NavigateToStudent -> {
                    makeToast(context , "Login Successful...!")
                    onSessionEvent(SessionEvent.ReloadSession)
                    onNavigateToStudent()
                }
                LoginResponseEvents.NavigateToTeacher -> {
                    makeToast(context , "Login Successful...!")
                    onSessionEvent(SessionEvent.ReloadSession)
                    onNavigateToTeacher()
                }

                LoginResponseEvents.NavigateToAdmin ->  {
                    makeToast(context , "Login Successful...!")
                    onSessionEvent(SessionEvent.ReloadSession)
                    onNavigateToAdmin()
                }
            }
        }
    }
    LoginScreen(
        state = state,
        onEvent = { event ->
            viewModel.onEvent(event)
        },
        onNavigateToSignUp = onNavigateToSignUp
    )
}

@Composable
fun LoginScreen(
    state: LoginFormState,
    onEvent: (LoginFormEvent) -> Unit,
    onNavigateToSignUp: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier
                .padding(top = 18.dp),
            text = "Login To Continue....!",
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
        )
        CustomTextField(
            modifier = Modifier
                .padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 12.dp),
            stateError = state.emailError,
            value = state.email,
            onValueChange = {
                onEvent(LoginFormEvent.EmailChanged(it))
            },
            label = "E-mail",
            placeHolder = "Enter Your Email",
            keyboardType = KeyboardType.Email
        )
        CustomTextField(
            modifier = Modifier
                .padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 12.dp),
            stateError = state.passwordError,
            value = state.password,
            onValueChange = {
                onEvent(LoginFormEvent.PasswordChanged(it))
            },
            label = "Password",
            placeHolder = "Enter Your Password",
            isPassword = true,
            keyboardType = KeyboardType.Password
        )
        CustomButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .size(60.dp),
            isLoading = state.isLoading,
            containerColor = PrimaryBlue,
            labelColor = BackGround,
            label = "Sign In",
        ) { onEvent(LoginFormEvent.Submit)}
        Row(
            Modifier.padding(bottom = 22.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                modifier = Modifier
                    .padding(top = 4.dp , start = 48.dp),
                text = " Don't Have A Account?",
                style = MaterialTheme.typography.displayMedium,
                fontSize = 18.sp,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                modifier = Modifier
                    .clickable {
                        onNavigateToSignUp()
                    }
                    .padding(top = 4.dp , start = 2.dp),
                text = "Sign Up",
                style = MaterialTheme.typography.displayMedium,
                fontSize = 18.sp,
                color = PrimaryBlue,
                fontWeight = FontWeight.Bold
            )
        }

    }

}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    var state by remember { mutableStateOf(LoginFormState()) }

    LoginScreen(
        state = state,
        onEvent = { e ->
            when(e){
                is LoginFormEvent.EmailChanged -> state = state.copy(email = e.email)
                is LoginFormEvent.PasswordChanged -> state = state.copy(password = e.password)
                LoginFormEvent.Submit -> {

                }
            }
        },
        onNavigateToSignUp = {}
    )

}