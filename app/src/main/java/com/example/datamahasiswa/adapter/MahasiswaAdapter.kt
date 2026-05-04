package com.example.datamahasiswa.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.datamahasiswa.R
import com.example.datamahasiswa.model.Mahasiswa

class MahasiswaAdapter(
    private val mahasiswaList: MutableList<Mahasiswa>
) : RecyclerView.Adapter<MahasiswaAdapter.MahasiswaViewHolder>() {

    // ── ViewHolder ────────────────────────────────────────────────────────────
    inner class MahasiswaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNomor    : TextView = itemView.findViewById(R.id.tvNomor)
        val tvNama     : TextView = itemView.findViewById(R.id.tvNama)
        val tvNim      : TextView = itemView.findViewById(R.id.tvNim)
        val tvJurusan  : TextView = itemView.findViewById(R.id.tvJurusan)
        val tvAngkatan : TextView = itemView.findViewById(R.id.tvAngkatan)
        val tvEmail    : TextView = itemView.findViewById(R.id.tvEmail)
    }

    // ── Adapter methods ───────────────────────────────────────────────────────
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MahasiswaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mahasiswa, parent, false)
        return MahasiswaViewHolder(view)
    }

    override fun onBindViewHolder(holder: MahasiswaViewHolder, position: Int) {
        val mahasiswa = mahasiswaList[position]
        holder.tvNomor.text    = (position + 1).toString()
        holder.tvNama.text     = mahasiswa.nama
        holder.tvNim.text      = "NIM: ${mahasiswa.nim}"
        holder.tvJurusan.text  = mahasiswa.jurusan
        holder.tvAngkatan.text = "Angkatan ${mahasiswa.angkatan}"
        holder.tvEmail.text    = mahasiswa.email
    }

    override fun getItemCount(): Int = mahasiswaList.size

    // ── Helper ────────────────────────────────────────────────────────────────
    fun updateData(newList: List<Mahasiswa>) {
        mahasiswaList.clear()
        mahasiswaList.addAll(newList)
        notifyDataSetChanged()
    }
}
