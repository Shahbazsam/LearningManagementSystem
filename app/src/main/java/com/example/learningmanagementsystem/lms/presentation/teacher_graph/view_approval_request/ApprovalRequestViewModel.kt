package com.example.learningmanagementsystem.lms.presentation.teacher_graph.view_approval_request

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.core.presentation.Destinations
import com.example.learningmanagementsystem.lms.domain.model.ApproveStudentModel
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ApprovalRequestViewModel(
    private val lmsUseCases: LMSUseCases,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(ApprovalRequestState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()


    val args = savedStateHandle.toRoute<Destinations.ViewApprovalRequestScreenRoute>()
    val courseId = args.courseId

    init {
        getEnrollmentRequest()
    }

    fun onEvent(event: ApprovalRequestEvent) {
        when (event) {
            ApprovalRequestEvent.Retry -> getEnrollmentRequest()
            is ApprovalRequestEvent.Submit -> {
                _state.update {
                    it.copy(
                        enrollmentId = event.enrollmentId
                    )
                }
                approveStudent()
            }
        }
    }

    private fun getEnrollmentRequest() {
        viewModelScope.launch {
            val useCase = lmsUseCases.getEnrollmentRequestUseCase
            useCase
                .invoke(courseId)
                .onSuccess { response ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            approvalRequests = response
                        )
                    }
                }
                .onError { error ->
                    _responseEvents.emit(SuccessAndErrorEvents.Error("$error, try again..!"))
                    _state.update {
                        it.copy(
                            isLoading = false,
                            isError = true
                        )
                    }
                }
        }
    }

    private fun approveStudent() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isApproving = true
                )
            }
            val useCase = lmsUseCases.approveStudentUseCase
            useCase
                .invoke(ApproveStudentModel(_state.value.enrollmentId!!, true))
                .onSuccess {
                    _responseEvents.emit(SuccessAndErrorEvents.Success("Approved Successfully"))
                    _state.update {
                        it.copy(
                            isApproving = false
                        )
                    }
                    getEnrollmentRequest()
                }
                .onError { error ->
                    _responseEvents.emit(SuccessAndErrorEvents.Error("$error, Try again..!"))
                    _state.update {
                        it.copy(
                            isApproving = false
                        )
                    }
                }
        }
    }
}
