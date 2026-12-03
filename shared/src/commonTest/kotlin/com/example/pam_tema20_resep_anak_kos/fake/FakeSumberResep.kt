package com.example.pam_tema20_resep_anak_kos.fake

import com.example.pam_tema20_resep_anak_kos.model.Resep
import com.example.pam_tema20_resep_anak_kos.data.SumberDataResep

/** TODO: TAMBAHAN KOIN & TEST */
class FakeSumberResep(private val data: List<Resep> = emptyList()) : SumberDataResep {
    var harusGagal: Boolean = false
    var pesanError: String = "Gagal memuat resep"
    override suspend fun ambilDaftar(): List<Resep> {
        check(!harusGagal) { pesanError }
        return data
    }
    override suspend fun kirim(resep: Resep) { check(!harusGagal) { pesanError } }
}
