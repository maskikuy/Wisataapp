package com.example.wisataapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.wisataapp.api.ApiClient
import com.example.wisataapp.model.LoginResponse
import com.example.wisataapp.model.UlasanResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DetailActivity : AppCompatActivity() {

    // Variabel Global
    private var idWisata: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // === 1. TOMBOL BACK (LOGIKA BARU) ===
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        // 2. Hubungkan Variabel dengan Layout
        val imgDetail = findViewById<ImageView>(R.id.imgDetail)
        val tvNama = findViewById<TextView>(R.id.tvNamaDetail)
        val tvHarga = findViewById<TextView>(R.id.tvHarga)
        val tvJam = findViewById<TextView>(R.id.tvJam)
        val tvDeskripsi = findViewById<TextView>(R.id.tvDeskripsiDetail)
        val btnNavigasi = findViewById<Button>(R.id.btnNavigasi)

        // Variabel Ulasan
        val btnKirim = findViewById<Button>(R.id.btnKirimUlasan)
        val etKomentar = findViewById<EditText>(R.id.etKomentarInput)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBarInput)

        // 3. Tangkap Data dari MainActivity
        idWisata = intent.getIntExtra("ID", 0)
        val nama = intent.getStringExtra("NAMA")
        val foto = intent.getStringExtra("FOTO")
        val deskripsi = intent.getStringExtra("DESKRIPSI")
        val harga = intent.getStringExtra("HARGA")
        val jam = intent.getStringExtra("JAM")
        val lat = intent.getDoubleExtra("LAT", 0.0)
        val lng = intent.getDoubleExtra("LNG", 0.0)

        // 4. Tampilkan Data Wisata
        tvNama.text = nama
        tvDeskripsi.text = deskripsi
        tvHarga.text = "Tiket: $harga"
        tvJam.text = "Buka: $jam"
        Glide.with(this).load(foto).into(imgDetail)

        // 5. LOAD ULASAN DARI SERVER
        getUlasanServer()

        // 6. TOMBOL NAVIGASI
        btnNavigasi.setOnClickListener {
            val gmmIntentUri = Uri.parse("google.navigation:q=$lat,$lng")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/dir/?api=1&destination=$lat,$lng")))
            }
        }

        // 7. LOGIKA KIRIM ULASAN
        // 6. LOGIKA KIRIM ULASAN
        // 6. LOGIKA KIRIM ULASAN
        btnKirim.setOnClickListener {
            val session = SessionManager(this)

            // Cek Login Dulu
            if (!session.isLogin()) {
                Toast.makeText(this, "Silakan Login dulu untuk mereview!", Toast.LENGTH_LONG).show()
                startActivity(Intent(this, LoginActivity::class.java))
                return@setOnClickListener
            }

            val komentar = etKomentar.text.toString()
            val rating = ratingBar.rating.toInt()
            val idUser = session.getUserId()


            if (komentar.isNotEmpty() && rating > 0) {
                // Pastikan ID Valid sebelum kirim
                if (idUser == 0 || idWisata == 0) {
                    Toast.makeText(this, "Data ID Kosong! Cek Pesan Debug di atas.", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                ApiClient.instance.kirimUlasan(idUser, idWisata, rating, komentar).enqueue(object : Callback<LoginResponse> {
                    override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                        if (response.isSuccessful) {
                            Toast.makeText(this@DetailActivity, "Terima kasih ulasannya!", Toast.LENGTH_SHORT).show()
                            etKomentar.setText("")
                            ratingBar.rating = 0f
                            getUlasanServer()
                        } else {
                            // Tampilkan pesan error dari server jika ada
                            Toast.makeText(this@DetailActivity, "Gagal: ${response.message()}", Toast.LENGTH_SHORT).show()
                        }
                    }
                    override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                        Toast.makeText(this@DetailActivity, "Error Koneksi: ${t.message}", Toast.LENGTH_SHORT).show()
                    }
                })
            } else {
                Toast.makeText(this, "Isi rating & komentar dulu!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun getUlasanServer() {
        val rvUlasan = findViewById<RecyclerView>(R.id.rvUlasan)
        rvUlasan.layoutManager = LinearLayoutManager(this)

        ApiClient.instance.getUlasan(idWisata).enqueue(object : Callback<UlasanResponse> {
            override fun onResponse(call: Call<UlasanResponse>, response: Response<UlasanResponse>) {
                if (response.isSuccessful) {
                    val listUlasan = response.body()?.data ?: emptyList()
                    rvUlasan.adapter = UlasanAdapter(listUlasan)
                }
            }
            override fun onFailure(call: Call<UlasanResponse>, t: Throwable) {
                // Silent error
            }
        })
    }
}