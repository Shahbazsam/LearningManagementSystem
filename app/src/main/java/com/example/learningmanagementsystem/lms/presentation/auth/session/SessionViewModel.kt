package com.example.learningmanagementsystem.lms.presentation.auth.session

import androidx.lifecycle.ViewModel
import com.example.learningmanagementsystem.core.auth.TokenProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SessionViewModel(
    private val tokenProvider: TokenProvider
) : ViewModel() {

    private val _state = MutableStateFlow(SessionState())
    val state = _state.asStateFlow()

    init {
        loadSession()
    }

    fun onEvent(event: SessionEvent){
        when(event){
            is SessionEvent.ReloadSession -> loadSession()
        }
    }

    private fun loadSession() {
        val sessionData = tokenProvider.getSession()

        if (sessionData != null){
            _state.update {
                it.copy(
                    isLoggedIn = true,
                    role = sessionData.role,
                    canStudy = sessionData.canStudy,
                    canTeach = sessionData.canTeach
                )
            }
        }
    }
}