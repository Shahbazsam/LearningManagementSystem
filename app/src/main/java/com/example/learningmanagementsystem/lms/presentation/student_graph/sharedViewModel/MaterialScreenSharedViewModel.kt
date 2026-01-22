package com.example.learningmanagementsystem.lms.presentation.student_graph.sharedViewModel

import androidx.lifecycle.ViewModel
import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MaterialScreenSharedViewModel : ViewModel() {
    private val _state = MutableStateFlow<GetMaterialsRequestModel?>(null)
    val state = _state.asStateFlow()

    fun onSelectChange(material : GetMaterialsRequestModel?) {
        _state.value = material
    }
}