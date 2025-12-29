package com.example.wisataapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // 1. Inisialisasi Tombol & Teks
        val tvNama = findViewById<TextView>(R.id.tvNamaProfil)
        val tvEmail = findViewById<TextView>(R.id.tvEmailProfil)
        val btnLogout = findViewById<Button>(R.id.btnLogout) // Pastikan ID ini sama dengan di XML
        val btnBack = findViewById<ImageButton>(R.id.btnBackProfile)

        // 2. Tampilkan Data User
        val session = SessionManager(this)
        tvNama.text = session.getNama() ?: "User"
        tvEmail.text = session.getEmail() ?: "-"

        // 3. LOGIKA TOMBOL BACK (Panah Kiri)
        btnBack.setOnClickListener {
            finish()
        }

        // 4. LOGIKA TOMBOL LOGOUT (Merah)
        btnLogout.setOnClickListener {
            // A. Hapus Data di HP
            session.logout()

            // B. Tampilkan Pesan
            Toast.makeText(this, "Berhasil Logout!", Toast.LENGTH_SHORT).show()

            // C. Pindah ke Halaman Login & Hapus Riwayat (Biar gak bisa di-back)
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}