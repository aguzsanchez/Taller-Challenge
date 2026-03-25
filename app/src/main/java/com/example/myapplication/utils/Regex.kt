package com.example.myapplication.utils

object Regex {
    val userRegex = Regex("^[a-zA-Z0-9]{3,}$")
    val passwordRegex = Regex("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$")
}