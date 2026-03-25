package com.example.myapplication.domain.usecases

import com.example.myapplication.data.repository.LoginRepository
import com.example.myapplication.utils.Regex

class LoginUseCase(
    private val repository: LoginRepository
) {
    suspend fun execute(username: String, password: String): Boolean {
        if (username.matches(Regex.userRegex) || password.matches(Regex.passwordRegex)) {
            throw IllegalArgumentException("Fields are not valid")
        }
        return repository.login(username, password)
    }
}