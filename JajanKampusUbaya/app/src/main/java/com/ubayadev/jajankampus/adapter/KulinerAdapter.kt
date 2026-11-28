package com.ubayadev.jajankampus.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ubayadev.jajankampus.Kuliner
import com.ubayadev.jajankampus.R
import com.ubayadev.jajankampus.ui.DetailKulinerActivity
import com.ubayadev.jajankampus.data.Kuliner
import com.ubayadev.jajankampus.databinding.ItemKulinerBinding

class KulinerAdapter(private val daftar: List<Kuliner>) :
    RecyclerView.Adapter<KulinerAdapter.KulinerViewHolder>() {

    class KulinerViewHolder(val binding: ItemKulinerBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KulinerViewHolder {
        val binding = ItemKulinerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return KulinerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KulinerViewHolder, position: Int) {
        val menu = daftar[position]
        with(holder.binding) {
            txtNamaMenu.text = menu.namaMenu
            txtNamaTempat.text = menu.namaTempat
            txtKategori.text = menu.kategori
            txtHarga.text = root.context.getString(R.string.harga_menu, menu.harga)
            txtLayanan.setText(if (menu.bisaBungkus) R.string.bisa_dibungkus else R.string.makan_di_tempat)
            root.setOnClickListener {
                val detail = Intent(root.context, DetailKulinerActivity::class.java)
                detail.putExtra(DetailKulinerActivity.EXTRA_NAMA, menu.namaMenu)
                detail.putExtra(DetailKulinerActivity.EXTRA_HARGA, menu.harga)
                detail.putExtra(DetailKulinerActivity.EXTRA_DESKRIPSI, menu.deskripsi)
                detail.putExtra(DetailKulinerActivity.EXTRA_ALAMAT, menu.alamat)
                menu.latitude?.let { detail.putExtra(DetailKulinerActivity.EXTRA_LATITUDE, it) }
                menu.longitude?.let { detail.putExtra(DetailKulinerActivity.EXTRA_LONGITUDE, it) }
                root.context.startActivity(detail)
            }
        }
    }

    override fun getItemCount(): Int = daftar.size
}