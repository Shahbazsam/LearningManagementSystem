package com.example.learningmanagementsystem.lms.presentation.auth.register

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.learningmanagementsystem.lms.presentation.auth.register.components.CustomOptionSelector
import com.example.learningmanagementsystem.ui.components.CustomButton
import com.example.learningmanagementsystem.ui.components.CustomTextField
import com.example.learningmanagementsystem.ui.components.RoleToggle
import com.example.learningmanagementsystem.ui.components.makeToast
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.PrimaryBlue
import com.example.learningmanagementsystem.ui.theme.TextPrimary
import com.example.learningmanagementsystem.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel


@Composable
fun RegisterScreenRoot(
    viewModel: RegisterViewModel = koinViewModel(),
    onNavigateToLogin: () -> Unit,
    onNavigateToStudent: () -> Unit,
    onNavigateToTeacher: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.responseEvents.collect { event ->
            when (event) {
                is RegisterResponseEvents.ErrorMessage -> makeToast(context, event.message)
                RegisterResponseEvents.NavigateToStudent -> {
                    makeToast(context, "Registration Successful")
                    onNavigateToStudent()
                }
                RegisterResponseEvents.NavigateToTeacher -> {
                    makeToast(context, "Registration Successful")
                    onNavigateToTeacher()
                }
            }
        }
    }

    RegisterScreen(
        state = state,
        onEvent = { event ->
            viewModel.onEvent(event)
        },
        onNavigateToLogin = onNavigateToLogin
    )
}

@Composable
fun RegisterScreen(
    state: RegisterFormState,
    onEvent: (RegisterFormEvent) -> Unit,
    onNavigateToLogin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier
                .padding(top = 18.dp),
            text = "Register To Continue....!",
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
        )
        Text(
            modifier = Modifier
                .padding(bottom = 8.dp),
            text = "Choose Your Role",
            style = MaterialTheme.typography.displayLarge,
            color = TextSecondary,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
        )
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            item {
                RoleToggle(
                    role = state.role,
                    onRoleChange = {
                        onEvent(RegisterFormEvent.RoleChanged(it))
                    }
                )
                CustomTextField(
                    modifier = Modifier
                        .padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 12.dp),
                    stateError = null,
                    value = state.firstName,
                    onValueChange = {
                        onEvent(RegisterFormEvent.FirstNameChanged(it))
                    },
                    label = "First Name",
                    placeHolder = "Enter Your First Name"
                )
                CustomTextField(
                    modifier = Modifier
                        .padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 12.dp),
                    stateError = null,
                    value = state.lastName,
                    onValueChange = {
                        onEvent(RegisterFormEvent.LastNameChanged(it))
                    },
                    label = "Last Name",
                    placeHolder = "Enter Your Last Name"
                )
                CustomTextField(
                    modifier = Modifier
                        .padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 12.dp),
                    stateError = state.emailError,
                    value = state.email,
                    onValueChange = {
                        onEvent(RegisterFormEvent.EmailChanged(it))
                    },
                    label = "Email",
                    placeHolder = "Enter Your Email",
                    keyboardType = KeyboardType.Email
                )
                CustomTextField(
                    stateError = state.passwordError,
                    value = state.password,
                    onValueChange = {
                        onEvent(RegisterFormEvent.PasswordChanged(it))
                    },
                    label = "Password",
                    placeHolder = "Enter Your Password",
                    isPassword = true,
                    keyboardType = KeyboardType.Password
                )
                CustomTextField(
                    modifier = Modifier
                        .padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 12.dp),
                    stateError = state.repeatedPasswordError,
                    value = state.repeatedPassword,
                    onValueChange = {
                        onEvent(RegisterFormEvent.RepeatedPasswordChanged(it))
                    },
                    label = "Repeat Password",
                    placeHolder = "Enter Your Password Again",
                    isPassword = true,
                    keyboardType = KeyboardType.Password
                )
                CustomOptionSelector(
                    label = "CanStudy?",
                    selected = state.canStudy,
                    onSelectedChange = { value -> 
                        onEvent(RegisterFormEvent.CanStudyChanged(value))
                    },
                    error = state.canStudyError
                )
                CustomOptionSelector(
                    label = "CanTeach?",
                    selected = state.canTeach,
                    onSelectedChange = { value ->
                        onEvent(RegisterFormEvent.CanTeachChanged(value))
                    },
                    error = state.canTeachError
                )
                CustomTextField(
                    stateError = null,
                    value = state.groupClass,
                    onValueChange = {
                        onEvent(RegisterFormEvent.GroupClassChanged(it))
                    },
                    label = "Group",
                    placeHolder = "Enter Your Group Code"
                )
            }
        }
        CustomButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .size(60.dp),
            isLoading = state.isLoading,
            containerColor = PrimaryBlue,
            labelColor = BackGround,
            label = "Register",
        ) { onEvent(RegisterFormEvent.Submit)}
        Row(
            Modifier.padding(bottom = 22.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                modifier = Modifier
                    .padding(top = 4.dp , start = 48.dp),
                text = " Already have a account ? ",
                style = MaterialTheme.typography.displayMedium,
                fontSize = 18.sp,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                modifier = Modifier
                    .clickable {
                        onNavigateToLogin()
                    }
                    .padding(top = 4.dp , start = 2.dp),
                text = "Log In ",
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
fun RegisterScreenPreview() {
    var state by remember { mutableStateOf(RegisterFormState()) }

    RegisterScreen(
        state = state,
        onEvent = { e ->
            when (e) {
                is RegisterFormEvent.FirstNameChanged -> state = state.copy(firstName = e.firstName)
                is RegisterFormEvent.LastNameChanged  -> state = state.copy(lastName = e.lastName)
                is RegisterFormEvent.EmailChanged     -> state = state.copy(email = e.email, emailError = null)
                is RegisterFormEvent.PasswordChanged  -> state = state.copy(password = e.password, passwordError = null)
                is RegisterFormEvent.RepeatedPasswordChanged ->
                    state = state.copy(repeatedPassword = e.repeatedPassword, repeatedPasswordError = null)
                is RegisterFormEvent.RoleChanged      -> state = state.copy(role = e.role)
                is RegisterFormEvent.CanStudyChanged -> state = state.copy(canStudy = e.canStudy)
                is RegisterFormEvent.CanTeachChanged -> state = state.copy(canTeach = e.canTeach)
                is RegisterFormEvent.GroupClassChanged-> state = state.copy(groupClass = e.groupClass)
                RegisterFormEvent.Submit              -> { }
            }
        },
        onNavigateToLogin = {}
    )
}