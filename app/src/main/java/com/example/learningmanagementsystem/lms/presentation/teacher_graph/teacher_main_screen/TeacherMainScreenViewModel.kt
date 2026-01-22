package com.example.learningmanagementsystem.lms.presentation.teacher_graph.teacher_main_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningmanagementsystem.core.domain.onError
import com.example.learningmanagementsystem.core.domain.onSuccess
import com.example.learningmanagementsystem.lms.domain.model.MakeCourseModel
import com.example.learningmanagementsystem.lms.domain.use_case.LMSUseCases
import com.example.learningmanagementsystem.lms.presentation.student_graph.student_main_screen.SuccessAndErrorEvents
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TeacherMainScreenViewModel(
    private val lmsUseCases: LMSUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(TeacherMainScreenState())
    val state = _state.asStateFlow()

    private val _responseEvents = MutableSharedFlow<SuccessAndErrorEvents>()
    val responseEvents = _responseEvents.asSharedFlow()

    init {
        getCourses()
    }

    fun onEvent(event: TeacherMainScreenEvent) {
        when (event) {
            TeacherMainScreenEvent.HideDialog -> {
                _state.update {
                    it.copy(
                        isMakingCourse = false
                    )
                }
            }

            is TeacherMainScreenEvent.OnDescriptionChanges -> {
                _state.update {
                    it.copy(
                        description = event.description
                    )
                }
            }

            is TeacherMainScreenEvent.OnTitleChanged -> {
                _state.update {
                    it.copy(
                        title = event.title
                    )
                }
            }

            TeacherMainScreenEvent.Retry -> getCourses()
            TeacherMainScreenEvent.ShowDialog -> {
                _state.update {
                    it.copy(
                        isMakingCourse = true
                    )
                }
            }

            TeacherMainScreenEvent.Submit -> makeCourse()
        }
    }

    private fun getCourses() {
        viewModelScope.launch {
            val useCase = lmsUseCases.getMyCoursesUseCase
            useCase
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

    private fun makeCourse() {
        viewModelScope.launch {
            val isTitleBlank = _state.value.title.isBlank()
            val isDescriptionBlank = _state.value.description.isBlank()

            _state.update {
                it.copy(
                    titleError = if (isTitleBlank) "Title can't be empty" else null,
                    descriptionError = if (isDescriptionBlank) "Description Can't be empty" else null
                )
            }
            if (isTitleBlank || isDescriptionBlank) return@launch

            _state.update {
                it.copy(
                    isMakingCourseLoading = true
                )
            }
            val useCase = lmsUseCases.createCourseUseCase
            useCase
                .invoke(MakeCourseModel(_state.value.title, _state.value.description))
                .onSuccess {
                    _responseEvents.emit(SuccessAndErrorEvents.Success("Course Created successfully"))
                    _state.update {
                        it.copy(
                            isMakingCourseLoading = false,
                            isMakingCourse = false
                        )
                    }
                    getCourses()
                }
                .onError { error ->
                    _responseEvents.emit(SuccessAndErrorEvents.Error("$error, Try again...!"))
                    _state.update {
                        it.copy(
                            isMakingCourseLoading = false
                        )
                    }
                }

        }
    }
}

