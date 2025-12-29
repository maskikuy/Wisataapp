package com.example.wisataapp.api

import com.example.wisataapp.model.LoginResponse
import com.example.wisataapp.model.UlasanResponse
import com.example.wisataapp.model.WisataResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    // Tambahkan di dalam interface ApiService
    @FormUrlEncoded
    @POST("api/ulasan")
    fun kirimUlasan(
        @Field("id_user") idUser: Int,
        @Field("id_wisata") idWisata: Int,
        @Field("rating") rating: Int,
        @Field("komentar") komentar: String
    ): Call<LoginResponse> // Kita pakai LoginResponse karena isinya cuma success & message

    @GET("api/ulasan/{id}")
    fun getUlasan(@Path("id") idWisata: Int): Call<UlasanResponse>
    @GET("api/wisata")
    fun getSemuaWisata(): Call<WisataResponse>


    @POST("api/login")
    fun loginUser(@Body request: Map<String, String>): Call<LoginResponse>

    @POST("api/register")
    fun registerUser(@Body request: Map<String, String>): Call<LoginResponse>
}