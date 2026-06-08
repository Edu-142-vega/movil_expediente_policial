package com.ute.expedientepoli.ui.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.expedientepoli.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    var username by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)
    var isSuccess by mutableStateOf(false)

    fun login() {
        viewModelScope.launch {
            isLoading = true
            error = null
            repository.login(username, password)
                .onSuccess { isSuccess = true }
                .onFailure { error = it.message }
            isLoading = false
        }
    }

    fun register() {
        viewModelScope.launch {
            isLoading = true
            error = null
            repository.register(username, email, password)
                .onSuccess { isSuccess = true }
                .onFailure { error = it.message }
            isLoading = false
        }
    }

    fun clearError() {
        error = null
    }
}
