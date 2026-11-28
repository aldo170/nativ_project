package com.ubayadev.jajankampus.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken
import com.ubayadev.jajankampus.R
import com.ubayadev.jajankampus.adapter.KulinerAdapter
import com.ubayadev.jajankampus.data.Kuliner
import com.ubayadev.jajankampus.databinding.FragmentDaftarKulinerBinding
import org.json.JSONException
import org.json.JSONObject

class DaftarKulinerFragment : Fragment() {
    private lateinit var binding: FragmentDaftarKulinerBinding

    private val gson = Gson()
    private var antrean: RequestQueue? = null
    private var permintaanAktif: StringRequest? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDaftarKulinerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvKuliner.layoutManager = LinearLayoutManager(requireContext())

        binding.btnFilter.setOnClickListener { (requireActivity() as MainActivity).bukaFilter() }

        val antreanView = Volley.newRequestQueue(requireContext())
        antrean = antreanView
        binding.btnCobaLagi.setOnClickListener { muatDaftar(binding, antreanView) }
        muatDaftar(binding, antreanView)
    }

    private fun muatDaftar(binding: FragmentDaftarKulinerBinding, antreanView: RequestQueue) {
        permintaanAktif?.cancel()
        binding.progressMemuat.visibility = View.VISIBLE
        binding.txtStatus.visibility = View.VISIBLE
        binding.txtStatus.setText(R.string.status_memuat_daftar)
        binding.btnCobaLagi.visibility = View.GONE
        binding.rvKuliner.visibility = View.GONE

        binding.txtRingkasan.visibility = View.GONE
        val indeks = (requireActivity() as MainActivity).indeksKategori()
        val kategori = resources.getStringArray(R.array.kategori_kuliner)[indeks]
        val metode = if (indeks == 0) Request.Method.GET else Request.Method.POST
        val permintaan = object : StringRequest(
            metode,
            URL_API,
            { respons -> bacaRespons(binding, respons, kategori, indeks == 0) },
            { error ->
                Log.e(TAG, "Permintaan daftar gagal", error)
                tampilkanGagal(binding, getString(R.string.status_gagal_koneksi))
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                return hashMapOf("kategori" to kategori)
            }
        }
        permintaanAktif = permintaan
        antreanView.add(permintaan)
    }

    private fun bacaRespons(
        binding: FragmentDaftarKulinerBinding,
        respons: String,
        kategori: String,
        semuaKategori: Boolean
    ) {
        try {
            val json = JSONObject(respons)
            if (json.getString("result") != "SUCCESS") {
                val pesan = json.getString("message")
                tampilkanGagal(binding, pesan)
                return
            }

            val tipeDaftar = object : TypeToken<List<Kuliner>>() {}.type
            val daftar: List<Kuliner> = gson.fromJson(json.getJSONArray("data").toString(), tipeDaftar)
            val adaMenu = daftar.isNotEmpty()

            binding.progressMemuat.visibility = View.GONE
            binding.rvKuliner.adapter = KulinerAdapter(daftar)
            binding.rvKuliner.visibility = if (adaMenu) View.VISIBLE else View.GONE
            binding.txtRingkasan.text = getString(R.string.ringkasan_menu, kategori, daftar.size)
            binding.txtRingkasan.visibility = View.VISIBLE
            binding.txtStatus.setText(if (semuaKategori) R.string.status_daftar_kosong else R.string.hasil_kosong)
            binding.txtStatus.visibility = if (adaMenu) View.GONE else View.VISIBLE
        } catch (error: JSONException) {
            Log.e(TAG, "Struktur respons API tidak sesuai", error)
            tampilkanGagal(binding, getString(R.string.status_gagal_format))
        } catch (error: JsonSyntaxException) {
            Log.e(TAG, "Data menu gagal dikonversi", error)
            tampilkanGagal(binding, getString(R.string.status_gagal_format))
        }
    }

    private fun tampilkanGagal(binding: FragmentDaftarKulinerBinding, pesan: String) {
        binding.progressMemuat.visibility = View.GONE
        binding.txtStatus.text = pesan
        binding.txtStatus.visibility = View.VISIBLE
        binding.btnCobaLagi.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        permintaanAktif?.cancel()
        permintaanAktif = null
        antrean?.stop()
        antrean = null
        super.onDestroyView()
    }

    private companion object {
        const val TAG = "DaftarKuliner"
        const val URL_API = "http://10.0.2.2/jajan_kampus_ubaya/get_kuliner.php"
    }
}