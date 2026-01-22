package com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen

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

class MaterialsScreenViewModel(
    private val lmsUseCases: LMSUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(MaterialsScreenState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    fun onEvent(event: MaterialScreenEvent) {
        when(event){
            MaterialScreenEvent.Retry -> getMaterials()
            is MaterialScreenEvent.OnCourseIdChanged -> {
                _state.update {
                    it.copy(
                        courseId = event.courseId
                    )
                }
                getMaterials()
            }
        }
    }

    private fun getMaterials() {
        viewModelScope.launch {
            _state.value.courseId?.let { id ->
                lmsUseCases.getMaterialsUseCase
                    .invoke(id)
                    .onSuccess { response ->
                        _state.update {
                            it.copy(
                                materials = response,
                                isLoading = false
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
    }
}