package com.example.pam_tema20_resep_anak_kos.fake

import com.example.pam_tema20_resep_anak_kos.data.FormDraf
import com.example.pam_tema20_resep_anak_kos.data.RepositoryResep
import com.example.pam_tema20_resep_anak_kos.data.SumberDataResep
import com.example.pam_tema20_resep_anak_kos.model.Resep
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeRepositoryResep(initial: List<Resep> = emptyList()) : RepositoryResep {
    private val resep = MutableStateFlow(initial)
    private var draf: FormDraf? = null
    var harusGagal = false
    var pesanError = "Gagal menyimpan resep"
    override fun pantauSemua(): Flow<List<Resep>> = resep
    override fun pantau(id: Int): Flow<Resep?> = resep.map { it.firstOrNull { item -> item.id == id } }
    override fun cari(id: Int): Resep? = resep.value.firstOrNull { it.id == id }
    override suspend fun inisialisasi() { check(!harusGagal) { pesanError } }
    override suspend fun segarkan(sumber: SumberDataResep) {
        check(!harusGagal) { pesanError }
        resep.value = sumber.ambilDaftar()
    }
    override suspend fun tambah(resep: Resep) {
        check(!harusGagal) { pesanError }
        this.resep.value = this.resep.value + resep
    }
    override suspend fun perbarui(resep: Resep) {
        check(!harusGagal) { pesanError }
        this.resep.value = this.resep.value.map { if (it.id == resep.id) resep else it }
    }
    override fun idBerikutnya(): Int = (resep.value.maxOfOrNull { it.id } ?: 0) + 1
    override fun ambilDraf(): FormDraf? = draf
    override fun simpanDraf(draf: FormDraf) { this.draf = draf }
    override fun hapusDraf() { draf = null }
}
