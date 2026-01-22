package com.example.learningmanagementsystem.lms.presentation.auth.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.auth.SessionData
import com.example.learningmanagementsystem.core.auth.TokenProvider
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.core.domain.validation.ValidateEmail
import com.example.learningmanagementsystem.core.domain.validation.ValidatePassword
import com.example.learningmanagementsystem.core.domain.validation.ValidateRepeatedPassword
import com.example.learningmanagementsystem.lms.domain.model.RegisterRequestModel
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val validateEmail: ValidateEmail,
    private val validatePassword: ValidatePassword,
    private val validateRepeatedPassword: ValidateRepeatedPassword,
    private val tokenProvider: TokenProvider,
    private val lmsUseCases: LMSUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(RegisterFormState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<RegisterResponseEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    fun onEvent(event: RegisterFormEvent) {
        when (event) {
            is RegisterFormEvent.EmailChanged -> {
                _state.update {
                    it.copy(
                        email = event.email,
                        emailError = null
                    )
                }
            }

            is RegisterFormEvent.FirstNameChanged -> {
                _state.update {
                    it.copy(
                        firstName = event.firstName
                    )
                }
            }

            is RegisterFormEvent.GroupClassChanged -> {
                _state.update {
                    it.copy(
                        groupClass = event.groupClass
                    )
                }
            }

            is RegisterFormEvent.LastNameChanged -> {
                _state.update {
                    it.copy(
                        lastName = event.lastName
                    )
                }
            }

            is RegisterFormEvent.PasswordChanged -> {
                _state.update {
                    it.copy(
                        password = event.password,
                        passwordError = null
                    )
                }
            }

            is RegisterFormEvent.RepeatedPasswordChanged -> {
                _state.update {
                    it.copy(
                        repeatedPassword = event.repeatedPassword,
                        repeatedPasswordError = null
                    )
                }
            }

            is RegisterFormEvent.CanStudyChanged -> {
                _state.update {
                    it.copy(
                        canStudy = event.canStudy,
                        canStudyError = null
                    )
                }
            }

            is RegisterFormEvent.CanTeachChanged -> {
                _state.update {
                    it.copy(
                        canTeach = event.canTeach,
                        canTeachError = null
                    )
                }
            }

            is RegisterFormEvent.RoleChanged -> {
                _state.update {
                    it.copy(
                        role = event.role
                    )
                }
            }

            RegisterFormEvent.Submit -> submit()
        }
    }

    private fun submit() {
        val emailResult = validateEmail.execute(state.value.email)
        val passwordResult = validatePassword.execute(state.value.password)
        val repeatedPasswordResult =
            validateRepeatedPassword.execute(state.value.password, state.value.repeatedPassword)
        val canTeachError = if (state.value.canTeach == null) "Choose one option....!" else null
        val canStudyError = if (state.value.canStudy == null) "Choose one option....!" else null

        val hasError = listOf(
            emailResult, passwordResult, repeatedPasswordResult
        ).any { !it.successful } || canTeachError != null || canStudyError != null

        if (hasError) {
            _state.update {
                it.copy(
                    emailError = emailResult.errorMessage,
                    passwordError = passwordResult.errorMessage,
                    repeatedPasswordError = repeatedPasswordResult.errorMessage,
                    canTeachError = canTeachError,
                    canStudyError = canStudyError
                )
            }
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            lmsUseCases.registerUseCase
                .invoke(
                    RegisterRequestModel(
                        firstName = _state.value.firstName,
                        lastName = _state.value.lastName,
                        email = _state.value.email,
                        password = _state.value.password,
                        role = _state.value.role,
                        canTeach = _state.value.canTeach!!,
                        canStudy = _state.value.canStudy!!,
                        groupClass = _state.value.groupClass.ifBlank { null }
                    )
                )
                .onSuccess { response ->
                    tokenProvider.saveSession(
                        session = SessionData(
                            token = response.token,
                            role = response.role,
                            canTeach = response.canTeach,
                            canStudy = response.canStudy
                        )
                    )
                    _state.update {
                        it.copy(
                            isLoading = false
                        )
                    }
                    if (response.role == 0) {
                        _responseEvents.emit(RegisterResponseEvents.NavigateToStudent)
                    } else {
                        _responseEvents.emit(RegisterResponseEvents.NavigateToTeacher)
                    }
                }
                .onError { response ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                        )
                    }
                    _responseEvents.emit(RegisterResponseEvents.ErrorMessage(response.toString()))
                }
        }
    }
}


sealed interface RegisterResponseEvents {
    data class ErrorMessage(val message: String) : RegisterResponseEvents

    data object NavigateToStudent : RegisterResponseEvents
    data object NavigateToTeacher : RegisterResponseEvents
}