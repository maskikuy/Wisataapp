package com.example.wisataapp.model

data class Ulasan(
    val id_ulasan: Int,
    val id_user: Int,
    val nama_lengkap: String, // Ini dapat dari JOIN tabel users
    val rating: Int,
    val komentar: String,
    val tanggal: String
)

data class UlasanResponse(
    val success: Boolean,
    val message: String,
    val data: List<Ulasan>
)