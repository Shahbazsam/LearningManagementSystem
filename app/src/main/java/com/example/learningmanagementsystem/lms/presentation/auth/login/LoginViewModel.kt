package com.example.learningmanagementsystem.lms.presentation.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.auth.SessionData
import com.example.learningmanagementsystem.core.auth.TokenProvider
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.core.domain.validation.ValidateEmail
import com.example.learningmanagementsystem.core.domain.validation.ValidatePassword
import com.example.learningmanagementsystem.lms.data.dtos.LoginRequestDto
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val validateEmail: ValidateEmail,
    private val validatePassword: ValidatePassword,
    private val tokenProvider: TokenProvider,
    private val lmsUseCases: LMSUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(LoginFormState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<LoginResponseEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    fun onEvent(event: LoginFormEvent){
        when(event){
            is LoginFormEvent.EmailChanged -> {
                _state.update {
                    it.copy(
                        email = event.email
                    )
                }
            }
            is LoginFormEvent.PasswordChanged -> {
                _state.update {
                    it.copy(
                        password = event.password
                    )
                }
            }
            LoginFormEvent.Submit -> submit()
        }
    }

    private fun submit(){
        val emailResult = validateEmail.execute(state.value.email)
        val passwordResult = validatePassword.execute(state.value.password)

        val hasError = listOf(
            emailResult, passwordResult
        ).any { !it.successful}

        if (hasError){
            _state.update {
                it.copy(
                    emailError = emailResult.errorMessage,
                    passwordError = passwordResult.errorMessage
                )
            }
            return
        }
        if (!hasError){
            viewModelScope.launch {
                _state.update {
                    it.copy(
                        isLoading = true
                    )
                }
                val result = lmsUseCases.loginUseCase.invoke(
                    LoginRequestDto(
                        email = _state.value.email,
                        password = _state.value.password
                    )
                )
                result
                    .onSuccess { response ->
                        tokenProvider.saveSession(
                            SessionData(
                                token = response.token ,
                                role =  response.role,
                                canTeach = response.canTeach,
                                canStudy = response.canStudy
                            )
                        )
                        _state.update {
                            it.copy(
                                isLoading = false
                            )
                        }
                        when(response.role){
                            0 -> _responseEvents.emit(LoginResponseEvents.NavigateToStudent)
                            1 -> _responseEvents.emit(LoginResponseEvents.NavigateToTeacher)
                            2 -> _responseEvents.emit(LoginResponseEvents.NavigateToAdmin)
                        }
                    }
                    .onError { errorMessage ->
                        _state.update {
                            it.copy(
                                isLoading = false
                            )
                        }
                        _responseEvents.emit(LoginResponseEvents.ErrorMessage(errorMessage.toString()))
                    }
            }
        }
    }
}



sealed interface LoginResponseEvents{
    data class ErrorMessage(val message: String): LoginResponseEvents

    data object NavigateToStudent: LoginResponseEvents
    data object NavigateToTeacher: LoginResponseEvents
    data object NavigateToAdmin: LoginResponseEvents

}