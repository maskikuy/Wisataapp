package com.example.wisataapp.model


data class Wisata(
    val id_wisata: Int,
    val nama_wisata: String,
    val kategori: String?,
    val deskripsi: String?,
    val foto_url: String?,
    val harga_tiket: String?,
    val jam_buka: String?,
    val posisi_lat: Double,
    val posisi_lng: Double
)


data class WisataResponse(
    val success: Boolean,
    val message: String,
    val data: List<Wisata>
)