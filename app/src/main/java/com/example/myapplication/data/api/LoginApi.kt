package com.example.myapplication.data.api

import com.example.myapplication.data.repository.LoginRepositoryImpl

interface LoginApi {

    @POST ("/v1/login")
    fun login(@Body request: LoginRepositoryImpl.LoginRequest): Response
}