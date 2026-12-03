package com.example.pam_tema20_resep_anak_kos.fake

import com.example.pam_tema20_resep_anak_kos.ai.AsistenResep
import com.example.pam_tema20_resep_anak_kos.ai.SaranResep
import kotlinx.coroutines.delay

class FakeSumberAsistenAi(private val hasil: SaranResep = SaranResep("Nasi telur", "Praktis", "Telur", com.example.pam_tema20_resep_anak_kos.ai.KategoriMasakan.Nasi, com.example.pam_tema20_resep_anak_kos.ai.AlatMasak.RiceCooker, com.example.pam_tema20_resep_anak_kos.ai.TingkatKesulitan.Mudah)) : AsistenResep {
    var harusGagal: Boolean = false
    var pesanError: String = "Gagal membuat saran"
    var pertanyaanTerakhir: String? = null
    var delayMillis: Long = 0
    override suspend fun sarankan(isi: String): Result<SaranResep> {
        pertanyaanTerakhir = isi
        delay(delayMillis)
        return if (harusGagal) Result.failure(IllegalStateException(pesanError)) else Result.success(hasil)
    }
}
