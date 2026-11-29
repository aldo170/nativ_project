package com.ubayadev.jajankampus.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.ubayadev.jajankampus.R
import androidx.fragment.app.Fragment
import com.example.jajankampusubaya.MainActivity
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
        binding.btnKembali.setOnClickListener { requireActivity().finish() }
        val kategori = resources.getStringArray(R.array.kategori_kuliner)
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, kategori)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerKategori.adapter = adapter
        binding.spinnerKategori.setSelection(utama.indeksKategori())
        binding.btnTerapkan.setOnClickListener {
            utama.terapkanKategori(binding.spinnerKategori.selectedItemPosition)
        }
        binding.btnReset.setOnClickListener { utama.terapkanKategori(0) }
    }
}