package com.example.wisataapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.model.Ulasan

class UlasanAdapter(private val listUlasan: List<Ulasan>) :
    RecyclerView.Adapter<UlasanAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNama: TextView = view.findViewById(R.id.tvNamaUser)
        val tvRating: TextView = view.findViewById(R.id.tvRatingAngka)
        val tvKomentar: TextView = view.findViewById(R.id.tvKomentar)
        val tvTanggal: TextView = view.findViewById(R.id.tvTanggal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ulasan, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ulasan = listUlasan[position]
        holder.tvNama.text = ulasan.nama_lengkap
        holder.tvRating.text = ulasan.rating.toString()
        holder.tvKomentar.text = ulasan.komentar

        // Ambil tanggal saja (10 karakter pertama: YYYY-MM-DD)
        try {
            holder.tvTanggal.text = ulasan.tanggal.substring(0, 10)
        } catch (e: Exception) {
            holder.tvTanggal.text = ulasan.tanggal
        }
    }

    override fun getItemCount() = listUlasan.size
}