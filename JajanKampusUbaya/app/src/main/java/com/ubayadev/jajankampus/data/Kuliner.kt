package com.ubayadev.jajankampus.data

import com.google.gson.annotations.SerializedName

data class Kuliner(val id: Int,
                   @SerializedName("nama_menu") val namaMenu: String,
                   @SerializedName("nama_tempat") val namaTempat: String,
                   val kategori: String,
                   val harga: Int,
                   @SerializedName("bisa_bungkus") val bisaBungkus: Boolean,
                   val deskripsi: String,
                   val alamat: String,
                   val latitude: Double?,
                   val longitude: Double?)