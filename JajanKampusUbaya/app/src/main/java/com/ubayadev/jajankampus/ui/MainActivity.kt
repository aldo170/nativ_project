package com.ubayadev.jajankampus.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ubayadev.jajankampus.R
import com.ubayadev.jajankampus.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            getSharedPreferences(packageName, Context.MODE_PRIVATE).edit().clear().apply()
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, DaftarKulinerFragment())
                .commit()
        }

        binding.btnBeranda.setOnClickListener {
            finish()
        }

        binding.btnMenu.setOnClickListener {
            supportFragmentManager.popBackStack()
        }
    }

    fun bukaFilter() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, FilterKulinerFragment())
            .addToBackStack(null)
            .commit()
    }

    fun indeksKategori(): Int {
        val pilihan = getSharedPreferences(packageName, Context.MODE_PRIVATE)
        val indeks = pilihan.getInt(KUNCI_KATEGORI, 0)
        return indeks.takeIf { it in resources.getStringArray(R.array.kategori_kuliner).indices } ?: 0
    }

    fun terapkanKategori(indeks: Int) {
        if (indeks !in resources.getStringArray(R.array.kategori_kuliner).indices) return
        getSharedPreferences(packageName, Context.MODE_PRIVATE)
            .edit().putInt(KUNCI_KATEGORI, indeks).apply()
        supportFragmentManager.popBackStack()
    }
    fun simpanFilter(kata: String, kategori: Int, harga: String, bungkus: Boolean) {
        getSharedPreferences(packageName, Context.MODE_PRIVATE)
            .edit()
            .putString("kata_kunci", kata)
            .putInt("filter_kategori", kategori)
            .putString("filter_harga", harga)
            .putBoolean("filter_bungkus", bungkus)
            .apply()
        supportFragmentManager.popBackStack()
    }

    private companion object {
        const val KUNCI_KATEGORI = "filter_kategori"
    }

}
