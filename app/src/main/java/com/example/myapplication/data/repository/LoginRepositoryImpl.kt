package com.example.myapplication.data.repository

import com.example.myapplication.data.api.LoginApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LoginRepositoryImpl (private val loginApi: LoginApi): LoginRepository {

    override suspend fun login(user: String, password: String): Boolean = withContext(Dispatchers.IO) {
        return loginApi.login(LoginRequest(user,password)).isSuccessful
    }

    data class LoginRequest(
        val user: String,
        val password: String
    )
}