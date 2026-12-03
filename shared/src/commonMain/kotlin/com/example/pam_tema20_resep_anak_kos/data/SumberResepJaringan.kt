package com.example.pam_tema20_resep_anak_kos.data

import com.example.pam_tema20_resep_anak_kos.model.Resep

open class SumberResepJaringan(private val api: ResepApi = ResepApi()) { // TODO: TAMBAHAN KOIN & TEST
    open suspend fun ambilDaftar(): List<Resep> = api.ambilDaftar().map { it.toDomain() } // TODO: TAMBAHAN KOIN & TEST
    open suspend fun kirim(resep: Resep) = api.kirim(resep.toDto())
}
