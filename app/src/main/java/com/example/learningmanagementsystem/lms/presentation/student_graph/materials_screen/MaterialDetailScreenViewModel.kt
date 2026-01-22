package com.example.learningmanagementsystem.lms.presentation.student_graph.materials_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.lms.domain.model.student.MarkAsReadResponseModel
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MaterialDetailScreenViewModel(
    private val lmsUseCases: LMSUseCases
) : ViewModel(){

    private val _state = MutableStateFlow(MaterialDetailScreenState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    fun onEvent(event : MaterialDetailScreenEvent) {
        when(event){
            is MaterialDetailScreenEvent.MarkAsRead -> markMaterialAsRead()
            is MaterialDetailScreenEvent.OnMaterialChange -> {
                _state.update {
                    it.copy(
                        material = event.material
                    )
                }
            }
        }
    }

    private fun markMaterialAsRead() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            _state.value.material?.id?.let { id ->
                lmsUseCases.markAsReadUseCase
                    .invoke(MarkAsReadResponseModel(materialId = id))
                    .onSuccess {
                        _state.update {
                            val material = it.material?.copy(isRead = true)
                            it.copy(
                                isLoading = false,
                                material = material
                            )
                        }
                    }
                    .onError { error ->
                        _responseEvents.emit(SuccessAndErrorEvents.Error("$error, Try again"))
                        _state.update {
                            it.copy(
                                isLoading = false
                            )
                        }
                    }
            }

        }
    }
}