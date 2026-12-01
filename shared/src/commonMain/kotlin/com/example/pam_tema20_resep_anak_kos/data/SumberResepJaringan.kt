package com.example.pam_tema20_resep_anak_kos.data

import com.example.pam_tema20_resep_anak_kos.model.Resep

class SumberResepJaringan(private val api: ResepApi = ResepApi()) {
    suspend fun ambilDaftar(): List<Resep> = api.ambilDaftar().map { it.toDomain() }
    suspend fun kirim(resep: Resep) = api.kirim(resep.toDto())
}
