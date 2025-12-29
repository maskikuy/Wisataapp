package com.example.wisataapp.model

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: User?
)

data class User(
    val id_user: Int,
    val nama_lengkap: String,
    val email: String
)