package com.example.myapplication.data.repository

interface LoginRepository {

    suspend fun login(user: String, password: String): Boolean
}