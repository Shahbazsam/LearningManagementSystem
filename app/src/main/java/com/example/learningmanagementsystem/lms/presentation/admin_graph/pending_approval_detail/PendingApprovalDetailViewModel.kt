package com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval_detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.lms.domain.model.admin.ApproveOrRejectCourseModel
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PendingApprovalDetailViewModel(
    private val lmsUseCases: LMSUseCases
): ViewModel() {

    private val _state = MutableStateFlow(PendingApprovalDetailState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    fun onEvent(event: PendingApprovalDetailEvent){
        when(event){
            is PendingApprovalDetailEvent.CourseIdChanged -> {
                _state.update {
                    it.copy(
                        courseId = event.id
                    )
                }
            }
            is PendingApprovalDetailEvent.IsApprovedChanged -> {
                _state.update {
                    it.copy(
                        isApproved = event.isApprovedOrNot
                    )
                }
            }
            is PendingApprovalDetailEvent.RejectionReasonChanged -> {
                _state.update {
                    it.copy(
                        rejectionReason = event.reason
                    )
                }
            }
            PendingApprovalDetailEvent.Submit -> submit()
        }
    }

    private fun submit(){
        val data = _state.value
        when{
            data.isApproved == null -> {
                sendError("Choose to Approve or reject")
                return
            }
            !data.isApproved && data.rejectionReason.isEmpty() -> {
                sendError("Please Mention Rejection Reason")
                return
            }
            data.courseId == null -> {
                sendError("CourseId can't be null")
                return
            }
        }
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            lmsUseCases.approveOrRejectUseCase
                .invoke(ApproveOrRejectCourseModel(data.courseId , data.isApproved , data.rejectionReason))
                .onSuccess {
                    _state.update {
                        it.copy(
                            isLoading = false
                        )
                    }
                    _responseEvents
                        .emit(SuccessAndErrorEvents.Success("Successfully Done"))
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isLoading = false
                        )
                    }
                    _responseEvents.emit(SuccessAndErrorEvents.Error(message = "$error, Try Again!"))
                }
        }
    }

    private fun sendError(msg: String){
        viewModelScope.launch {
            _responseEvents
                .emit(SuccessAndErrorEvents.Error(msg))
        }
    }
}