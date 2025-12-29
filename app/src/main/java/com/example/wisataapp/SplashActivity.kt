package com.example.wisataapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Tahan layar selama 2000ms (2 detik)
        Handler(Looper.getMainLooper()).postDelayed({

            val session = SessionManager(this)

            if (session.isLogin()) {
                // Kalau sudah login -> Langsung Dashboard
                startActivity(Intent(this, MainActivity::class.java))
            } else {
                // Kalau belum -> Ke halaman Login
                startActivity(Intent(this, LoginActivity::class.java))
            }

            finish() // Tutup Splash biar gak balik lagi kesini

        }, 2000)
    }
}