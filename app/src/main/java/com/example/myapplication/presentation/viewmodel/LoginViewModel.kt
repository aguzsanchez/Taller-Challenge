package com.example.myapplication.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.domain.usecases.LoginUseCase

class LoginViewModel constructor(private val loginUseCase: LoginUseCase) : ViewModel() {

    private val _state = MutableLiveData<LoginState>(LoginState.Idle)
    val state: LiveData<LoginState> = _state

    fun login(username: String, password: String) {

        viewModelScope.launch {
            try {
                _state.value = LoginState.Loading

                val success = loginUseCase.execute(username, password)

                if (success) {
                    _state.value = LoginState.Success(username)
                } else {
                    _state.value = LoginState.Error("Invalid credentials")
                }

            } catch (e: Exception) {
                _state.value = LoginState.Error(e.message ?: "Unknown error")
            }
        }
    }
}


sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val username: String) : LoginState()
    data class Error(val message: String) : LoginState()
}