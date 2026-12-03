package com.example.pam_tema20_resep_anak_kos.data

import com.example.pam_tema20_resep_anak_kos.model.Resep

// TODO: TAMBAHAN KOIN & TEST
interface SumberDataResep {
    suspend fun ambilDaftar(): List<Resep>
    suspend fun kirim(resep: Resep)
}

// TODO: TAMBAHAN KOIN & TEST
class SumberResepJaringan(private val api: ResepApi = ResepApi()) : SumberDataResep {
    override suspend fun ambilDaftar(): List<Resep> = api.ambilDaftar().map { it.toDomain() }
    override suspend fun kirim(resep: Resep) { api.kirim(resep.toDto()) }
}
