package com.example.pam_tema20_resep_anak_kos.ai

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class SaranResep(
    val namaResep: String,
    val deskripsi: String,
    val bahan: String,
    @SerialName("kategori") val kategori: KategoriMasakan,
    @SerialName("alat") val alat: AlatMasak,
    @SerialName("kesulitan") val kesulitan: TingkatKesulitan,
    val estimasiWaktuMenit: Int? = null,
    val alasan: String? = null
)
