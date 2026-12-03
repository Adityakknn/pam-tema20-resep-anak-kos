package com.example.pam_tema20_resep_anak_kos.ai

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class KategoriMasakan(val label: String) { @SerialName("Nasi") Nasi("Nasi"), @SerialName("Mie") Mie("Mie"), @SerialName("Telur") Telur("Telur"), @SerialName("Sayur") Sayur("Sayur"), @SerialName("Camilan") Camilan("Camilan"), @SerialName("Minuman") Minuman("Minuman"), @SerialName("Lainnya") Lainnya("Lainnya") }
@Serializable
enum class AlatMasak(val label: String) { @SerialName("Rice cooker") RiceCooker("Rice cooker"), @SerialName("Kompor") Kompor("Kompor"), @SerialName("Tanpa kompor") TanpaKompor("Tanpa kompor") }
@Serializable
enum class TingkatKesulitan(val label: String) { @SerialName("Mudah") Mudah("Mudah"), @SerialName("Sedang") Sedang("Sedang"), @SerialName("Sulit") Sulit("Sulit") }

val daftarKategori = KategoriMasakan.entries
val daftarAlatMasak = AlatMasak.entries
val daftarKesulitan = TingkatKesulitan.entries
