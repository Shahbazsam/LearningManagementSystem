package com.example.learningmanagementsystem.lms.presentation.admin_graph.pending_approval

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PendingApprovalScreenViewModel(
    private val lmsUseCases: LMSUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(PendingApprovalScreenState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    init {
        getRequests()
    }

    fun onEvent(event: PendingApprovalScreenEvents){
        when(event){
            PendingApprovalScreenEvents.Retry -> getRequests()
        }
    }

    private fun getRequests(){
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            val useCase = lmsUseCases.getPendingCoursesUseCase
            useCase.invoke()
                .onSuccess { requests ->
                    _state.update {
                        it.copy(
                            pendingList = requests,
                            isLoading = false
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            isError = true
                        )
                    }
                    _responseEvents.emit(SuccessAndErrorEvents.Error(message = "$error, Try Again!"))
                }
        }
    }
}