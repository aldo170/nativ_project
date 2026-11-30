package com.ubayadev.jajankampus.ui

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ubayadev.jajankampus.R
import com.ubayadev.jajankampus.databinding.ActivityMainBinding
import androidx.fragment.app.FragmentManager

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnBeranda.setOnClickListener { finish() }
        binding.btnMenu.setOnClickListener {
            supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, DaftarKulinerFragment())
                .commit()
        }
    }

    fun bukaFilter() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, FilterKulinerFragment())
            .addToBackStack(null)
            .commit()
    }

    // Antarmuka penyimpanan kategori yang dipakai Fragment milik B.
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

    private companion object {
        const val KUNCI_KATEGORI = "filter_kategori"
    }
}
