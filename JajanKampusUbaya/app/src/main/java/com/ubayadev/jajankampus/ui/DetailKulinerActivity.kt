package com.ubayadev.jajankampus.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ubayadev.jajankampus.R
import com.ubayadev.jajankampus.databinding.ActivityDetailKulinerBinding

class DetailKulinerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityDetailKulinerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.txtNamaMenu.text = intent.getStringExtra(EXTRA_NAMA).orEmpty()
        binding.txtHarga.text = getString(R.string.harga_menu, intent.getIntExtra(EXTRA_HARGA, 0))
        binding.txtDeskripsi.text = intent.getStringExtra(EXTRA_DESKRIPSI).orEmpty()
        binding.txtAlamat.text = intent.getStringExtra(EXTRA_ALAMAT).orEmpty()

        val punyaTitik = intent.hasExtra(EXTRA_LATITUDE) && intent.hasExtra(EXTRA_LONGITUDE)
        val lintang = intent.getDoubleExtra(EXTRA_LATITUDE, 0.0)
        val bujur = intent.getDoubleExtra(EXTRA_LONGITUDE, 0.0)
        val titikValid = punyaTitik && lintang.isFinite() && bujur.isFinite() &&
            lintang in -90.0..90.0 && bujur in -180.0..180.0

        val uriPeta = if (titikValid) {
            binding.txtStatusLokasi.setText(R.string.lokasi_gerai_tersedia)
            binding.btnBukaLokasi.setText(R.string.buka_lokasi_gerai)
            Uri.parse("geo:0,0?q=$lintang,$bujur")
        } else {
            binding.txtStatusLokasi.setText(R.string.lokasi_latihan)
            binding.btnBukaLokasi.setText(R.string.buka_lokasi)
            Uri.parse("geo:0,0?q=Universitas%20Surabaya")
        }

        binding.btnBukaLokasi.setOnClickListener {
            try {
                startActivity(Intent(Intent.ACTION_VIEW, uriPeta))
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(this, R.string.tanpa_peta, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    companion object {
        const val EXTRA_NAMA = "nama_menu"
        const val EXTRA_HARGA = "harga"
        const val EXTRA_DESKRIPSI = "deskripsi"
        const val EXTRA_ALAMAT = "alamat"
        const val EXTRA_LATITUDE = "latitude"
        const val EXTRA_LONGITUDE = "longitude"
    }
}
