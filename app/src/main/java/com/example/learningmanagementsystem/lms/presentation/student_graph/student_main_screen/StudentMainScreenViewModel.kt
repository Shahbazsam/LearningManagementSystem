package com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.lms.domain.model.JoinCourseRequestModel
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class StudentMainScreenViewModel(
    private val lmsUseCases: LMSUseCases
) : ViewModel() {
    private val _state = MutableStateFlow(StudentMainScreenState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    init {
        getCourses()
    }

    fun onEvent(event: StudentMainScreenAction) {
        when (event) {
            StudentMainScreenAction.HideDialog -> {
                _state.update {
                    it.copy(
                        isJoinIngCourse = false
                    )
                }
            }

            is StudentMainScreenAction.OnInvitationCodeChange -> {
                _state.update {
                    it.copy(
                        invitationCode = event.invitationCode
                    )
                }
            }

            StudentMainScreenAction.ShowDialog -> {
                _state.update {
                    it.copy(
                        isJoinIngCourse = true
                    )
                }
            }

            StudentMainScreenAction.Submit -> joinCourse()
            StudentMainScreenAction.Retry -> getCourses()
        }
    }

    private fun getCourses() {
        viewModelScope.launch {
            val courseUseCase = lmsUseCases.getCourseUseCase
            courseUseCase
                .invoke()
                .onSuccess { response ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            course = response
                        )
                    }
                }
                .onError { error ->
                    _responseEvents.emit(SuccessAndErrorEvents.Error(error.toString()))
                    _state.update {
                        it.copy(
                            isLoading = false,
                            isError = true
                        )
                    }
                }
        }
    }

    private fun joinCourse() {
        viewModelScope.launch {
            val joinCourseUseCase = lmsUseCases.joinCourseUseCase
            joinCourseUseCase
                .invoke(JoinCourseRequestModel(invitationCode = _state.value.invitationCode))
                .onSuccess { response ->
                    _responseEvents.emit(SuccessAndErrorEvents.Success("Course Joined Successfully"))
                    _state.update {
                        it.copy(
                            isJoinIngCourse = false
                        )
                    }
                    getCourses()
                }
                .onError { error ->
                    _responseEvents.emit(SuccessAndErrorEvents.Error("$error, Try again"))
                }
        }
    }
}


sealed interface SuccessAndErrorEvents {
    data class Error(val message: String) : SuccessAndErrorEvents
    data class Success(val message: String) : SuccessAndErrorEvents
}