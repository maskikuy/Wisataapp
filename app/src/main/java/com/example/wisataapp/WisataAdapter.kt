package com.example.wisataapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.wisataapp.model.Wisata

class WisataAdapter(
    private val listWisata: List<Wisata>,
    private val onItemClick: (Wisata) -> Unit
) : RecyclerView.Adapter<WisataAdapter.ViewHolder>() {

    // 1. Sesuaikan ViewHolder dengan ID di Layout Baru (item_wisata.xml)
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNama: TextView = view.findViewById(R.id.tvNamaWisata) // ID Baru
        val tvKategori: TextView = view.findViewById(R.id.tvKategori)
        val imgWisata: ImageView = view.findViewById(R.id.imgWisata)
        // Deskripsi dihapus dari kartu depan agar rapi
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wisata, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val wisata = listWisata[position]

        // 2. Masukkan Data ke Text
        holder.tvNama.text = wisata.nama_wisata

        // Pakai "Wisata" kalau kategorinya kosong/null
        holder.tvKategori.text = wisata.kategori ?: "Wisata"

        // 3. Load Gambar dengan Glide (Lebih Aman)
        Glide.with(holder.itemView.context)
            .load(wisata.foto_url)
            .placeholder(android.R.drawable.ic_menu_gallery) // Gambar loading
            .error(android.R.drawable.stat_notify_error)     // Gambar tanda seru jika link error
            .centerCrop() // Agar gambar full memenuhi kotak
            .into(holder.imgWisata)

        // 4. Klik Kartu
        holder.itemView.setOnClickListener { onItemClick(wisata) }
    }

    override fun getItemCount() = listWisata.size
}