package com.example.wisataapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageButton // Pastikan ini ada
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.api.ApiClient
import com.example.wisataapp.model.Wisata
import com.example.wisataapp.model.WisataResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private var listWisataOriginal: List<Wisata> = ArrayList()
    private lateinit var adapter: WisataAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. PANGGIL DATA DARI SERVER
        getDataWisata()

        // 2. TOMBOL PROFIL (Ini yang bikin error tadi)
        val btnProfile = findViewById<ImageButton>(R.id.btnProfile)
        btnProfile.setOnClickListener {
            // PERBAIKAN: Gunakan this@MainActivity, bukan this saja
            val intent = Intent(this@MainActivity, ProfileActivity::class.java)
            startActivity(intent)
        }

        // 3. LOGIKA PENCARIAN
        val etSearch = findViewById<EditText>(R.id.etSearch)
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                filterData(s.toString())
            }
        })
    }

    private fun getDataWisata() {
        ApiClient.instance.getSemuaWisata().enqueue(object : Callback<WisataResponse> {
            override fun onResponse(call: Call<WisataResponse>, response: Response<WisataResponse>) {
                if (response.isSuccessful) {
                    listWisataOriginal = response.body()?.data ?: emptyList()
                    setupRecyclerView(listWisataOriginal)
                }
            }

            override fun onFailure(call: Call<WisataResponse>, t: Throwable) {
                // Gunakan this@MainActivity agar tidak error context
                Toast.makeText(this@MainActivity, "Gagal ambil data: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun setupRecyclerView(list: List<Wisata>) {
        val rvWisata = findViewById<RecyclerView>(R.id.rvWisata)

        adapter = WisataAdapter(list) { wisataClicked ->
            // Gunakan this@MainActivity di sini juga
            val intent = Intent(this@MainActivity, DetailActivity::class.java)
            intent.putExtra("ID", wisataClicked.id_wisata)
            intent.putExtra("NAMA", wisataClicked.nama_wisata)
            intent.putExtra("FOTO", wisataClicked.foto_url)
            intent.putExtra("DESKRIPSI", wisataClicked.deskripsi)
            intent.putExtra("HARGA", wisataClicked.harga_tiket)
            intent.putExtra("JAM", wisataClicked.jam_buka)
            intent.putExtra("LAT", wisataClicked.posisi_lat)
            intent.putExtra("LNG", wisataClicked.posisi_lng)
            startActivity(intent)
        }
        rvWisata.adapter = adapter
    }

    private fun filterData(keyword: String) {
        val filteredList = ArrayList<Wisata>()
        for (item in listWisataOriginal) {
            if (item.nama_wisata.lowercase(Locale.getDefault()).contains(keyword.lowercase(Locale.getDefault()))) {
                filteredList.add(item)
            }
        }
        setupRecyclerView(filteredList)
    }
}