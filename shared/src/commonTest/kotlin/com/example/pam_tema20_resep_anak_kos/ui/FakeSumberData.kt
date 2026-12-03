package com.example.pam_tema20_resep_anak_kos.ui

import com.example.pam_tema20_resep_anak_kos.ai.*
import com.example.pam_tema20_resep_anak_kos.data.SumberResepJaringan
import com.example.pam_tema20_resep_anak_kos.data.FormDraf
import com.example.pam_tema20_resep_anak_kos.data.FormResepStore
import com.example.pam_tema20_resep_anak_kos.model.Resep

class FakeFormResepStore : FormResepStore {
    val dataInMemory = mutableListOf<Resep>()
    var draf: FormDraf? = null
    override fun cari(id: Int): Resep? = dataInMemory.firstOrNull { it.id == id }
    override fun idBerikutnya(): Int = (dataInMemory.maxOfOrNull { it.id } ?: 0) + 1
    override fun ambilDraf(): FormDraf? = draf
    override fun simpanDraf(draf: FormDraf) { this.draf = draf }
    override fun hapusDraf() { draf = null }
    override suspend fun tambah(resep: Resep) { dataInMemory.add(resep) }
    override suspend fun perbarui(resep: Resep) {
        val index = dataInMemory.indexOfFirst { it.id == resep.id }
        if (index >= 0) dataInMemory[index] = resep else dataInMemory.add(resep)
    }
}
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel
import kotlinx.coroutines.delay

class FakeSumberResep : SumberResepJaringan() {
    var harusGagal = false
    var pesanError = "Gagal memuat data"
    var jedaMillis = 0L
    val dataInMemory = mutableListOf<Resep>()
    override suspend fun ambilDaftar(): List<Resep> {
        check(!harusGagal) { pesanError }
        return dataInMemory.toList()
    }
}

class FakeSumberAsistenAi : AsistenResep {
    var harusGagal = false
    var pesanError = "Gagal memuat data"
    var respons: SaranResep = SaranResep("Nasi telur", "Masak telur", "Telur", KategoriMasakan.Nasi, AlatMasak.RiceCooker, TingkatKesulitan.Mudah)
    override suspend fun sarankan(isi: String): Result<SaranResep> {
        delay(jedaMillis)
        return if (harusGagal) Result.failure(IllegalStateException(pesanError)) else Result.success(respons)
    }
}

// TODO: TAMBAHAN KOIN & TEST
val modulUji = module {
    single { FakeSumberResep() }
    single<AsistenResep> { FakeSumberAsistenAi() }
    viewModel { (ai: AsistenResep) -> AsistenViewModel(ai) }
    viewModel { (id: Int?) -> FormResepViewModel(id, FakeFormResepStore()) }
}
