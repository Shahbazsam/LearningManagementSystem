package com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.core.domain.validation.ValidateDescription
import com.example.learningmanagementsystem.core.domain.validation.ValidateTitle
import com.example.learningmanagementsystem.core.domain.validation.ValidateTopic
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.component.DataHolder
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TeacherMaterialScreenViewModel(
    private val lmsUseCases: LMSUseCases,
    private val validateDescription: ValidateDescription,
    private val validateTitle: ValidateTitle,
    private val validateTopic: ValidateTopic
) : ViewModel() {

    private val _state = MutableStateFlow(TeacherMaterialScreenState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    fun onEvent(event: TeacherMaterialScreenEvent) {
        when (event) {
            is TeacherMaterialScreenEvent.OnAttachmentUrlChanged -> {
                _state.update {
                    it.copy(
                        attachmentUrl = event.url
                    )
                }
            }

            is TeacherMaterialScreenEvent.OnCourseChanged -> {
                _state.update {
                    it.copy(
                        courseId = event.courseId
                    )
                }
                getMaterials()
            }

            is TeacherMaterialScreenEvent.OnDescriptionChanged -> {
                _state.update {
                    it.copy(
                        description = event.description,
                        descriptionError = null
                    )
                }
            }

            is TeacherMaterialScreenEvent.OnFileChanged -> {
                _state.update {
                    it.copy(
                        file = event.uri
                    )
                }
            }

            is TeacherMaterialScreenEvent.OnTitleChanged -> {
                _state.update {
                    it.copy(
                        title = event.title,
                        titleError = null
                    )
                }
            }

            is TeacherMaterialScreenEvent.OnTopicChanged -> {
                _state.update {
                    it.copy(
                        topic = event.topic,
                        topicError = null
                    )
                }
            }

            TeacherMaterialScreenEvent.Retry -> getMaterials()
            is TeacherMaterialScreenEvent.OnMaterialDelete -> deleteMaterial(event.id)
            TeacherMaterialScreenEvent.OnCreatePost -> createPost()
        }
    }

    private fun getMaterials() {
        viewModelScope.launch {
            _state.value.courseId?.let { id ->
                lmsUseCases.getMaterialsForTeacherUseCase
                    .invoke(id)
                    .onSuccess { response ->
                        _state.update {
                            it.copy(
                                materials = response,
                                isLoadingMaterials = false
                            )
                        }
                    }
                    .onError { error ->
                        _responseEvents.emit(SuccessAndErrorEvents.Error(error.toString()))
                        _state.update {
                            it.copy(
                                isLoadingMaterials = false,
                                isGettingMaterialError = true
                            )
                        }
                    }
            }
        }
    }

    private fun createPost() {
        val currentState = _state.value
        val titleResult = validateTitle.execute(currentState.title)
        val descriptionResult = validateDescription.execute(currentState.description)
        val topicResult = validateTopic.execute(currentState.topic)

        val hasError = listOf(
            titleResult, descriptionResult, topicResult
        ).any { !it.successful }

        if (hasError) {
            _state.update {
                it.copy(
                    topicError = topicResult.errorMessage,
                    titleError = titleResult.errorMessage,
                    descriptionError = descriptionResult.errorMessage
                )
            }
            return
        }
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoadingCreatingPost = true
                )
            }
            lmsUseCases.createPostUseCase
                .invoke(
                    DataHolder(
                        title = currentState.title,
                        description = currentState.description,
                        topic = currentState.topic,
                        courseId = currentState.courseId!!,
                        uri = currentState.file,
                        attachmentUrl = currentState.attachmentUrl
                    )
                )
                .onSuccess {
                    _state.update {
                        it.copy(
                            isLoadingCreatingPost = false
                        )
                    }
                    _responseEvents.emit(SuccessAndErrorEvents.Success("Post Created Successfully!"))
                }
                .onError {
                    _state.update {
                        it.copy(
                            isLoadingCreatingPost = false
                        )
                    }
                    _responseEvents.emit(SuccessAndErrorEvents.Error("Couldn't Create Post!"))
                }
        }
    }

    private fun deleteMaterial(id: Int) {
        viewModelScope.launch {
            lmsUseCases.deleteMaterialUseCase
                .invoke(id)
                .onSuccess {
                    _responseEvents.emit(SuccessAndErrorEvents.Success("Post deleted Successfully!"))
                }
                .onError {
                    _responseEvents.emit(SuccessAndErrorEvents.Error("Couldn't delete material!"))
                }
        }

    }
}