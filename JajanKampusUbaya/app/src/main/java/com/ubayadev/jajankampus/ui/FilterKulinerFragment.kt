package com.ubayadev.jajankampus.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.ubayadev.jajankampus.R
import androidx.fragment.app.Fragment
import com.ubayadev.jajankampus.databinding.FragmentFilterKulinerBinding

class FilterKulinerFragment : Fragment() {
    private lateinit var binding: FragmentFilterKulinerBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFilterKulinerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val utama = requireActivity() as MainActivity
        binding.btnKembali.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        val kategori = resources.getStringArray(R.array.kategori_kuliner)
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, kategori)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerKategori.adapter = adapter
        binding.spinnerKategori.setSelection(utama.indeksKategori())
        binding.btnTerapkan.setOnClickListener {
            utama.terapkanKategori(binding.spinnerKategori.selectedItemPosition)
        }

        binding.btnReset.setOnClickListener { utama.terapkanKategori(0) }
        // Mengambil filter yang tersimpan
        val prefs = requireActivity().getSharedPreferences(
            requireActivity().packageName,
            android.content.Context.MODE_PRIVATE
        )

        binding.inputKataKunci.setText(
            prefs.getString("kata_kunci", "")
        )

        binding.spinnerKategori.setSelection(utama.indeksKategori())

        when (prefs.getString("filter_harga", "semua")) {
            "sampai" -> binding.radioHarga.check(R.id.radio_sampai_15000)
            "atas" -> binding.radioHarga.check(R.id.radio_di_atas_15000)
            else -> binding.radioHarga.check(R.id.radio_semua)
        }

        binding.checkBungkus.isChecked =
            prefs.getBoolean("filter_bungkus", false)

        binding.btnTerapkan.setOnClickListener {

            val harga = when (binding.radioHarga.checkedRadioButtonId) {
                R.id.radio_sampai_15000 -> "sampai"
                R.id.radio_di_atas_15000 -> "atas"
                else -> "semua"
            }

            utama.simpanFilter(
                binding.inputKataKunci.text.toString().trim(),
                binding.spinnerKategori.selectedItemPosition,
                harga,
                binding.checkBungkus.isChecked
            )
        }

        binding.btnReset.setOnClickListener {
            utama.simpanFilter("", 0, "semua", false)
        }
    }
}

