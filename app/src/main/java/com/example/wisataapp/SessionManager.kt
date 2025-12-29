package com.example.wisataapp

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = prefs.edit()

    // Simpan Data User saat Login
    fun saveUser(id: Int, nama: String, email: String) {
        editor.putInt("ID_USER", id)
        editor.putString("NAMA", nama)
        editor.putString("EMAIL", email)
        editor.putBoolean("IS_LOGIN", true)
        editor.apply()
    }

    // Cek apakah sudah login?
    fun isLogin(): Boolean {
        return prefs.getBoolean("IS_LOGIN", false)
    }

    // Ambil Nama User (Buat ditampilkan di Profil)
    fun getNama(): String? {
        return prefs.getString("NAMA", null)
    }

    // Ambil Email User
    fun getEmail(): String? {
        return prefs.getString("EMAIL", null)
    }

    // Hapus Data (Logout)
    fun logout() {
        editor.clear()
        editor.apply()

    }
    fun getUserId(): Int {
        return prefs.getInt("ID_USER", 0) // Default 0 kalau belum login
    }
}