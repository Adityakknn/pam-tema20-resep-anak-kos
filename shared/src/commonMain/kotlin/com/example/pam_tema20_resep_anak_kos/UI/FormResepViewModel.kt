package com.example.pam_tema20_resep_anak_kos.ui

import androidx.lifecycle.ViewModel
import com.example.pam_tema20_resep_anak_kos.data.RepositoryResep
import com.example.pam_tema20_resep_anak_kos.data.ResepRepository
import com.example.pam_tema20_resep_anak_kos.data.SumberResepJaringan
import com.example.pam_tema20_resep_anak_kos.data.SumberDataResep
import com.example.pam_tema20_resep_anak_kos.data.FormDraf
import com.example.pam_tema20_resep_anak_kos.model.Alat
import com.example.pam_tema20_resep_anak_kos.model.Bahan
import com.example.pam_tema20_resep_anak_kos.model.Resep
import com.example.pam_tema20_resep_anak_kos.model.StatusResep
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.Job

// TODO: TAMBAHAN KOIN & TEST
class FormResepViewModel(
    private val idResep: Int? = null,
    private val repository: RepositoryResep = ResepRepository,
    private val sumberJaringan: SumberDataResep = SumberResepJaringan()
) : ViewModel() {
    private var penyimpananDrafAktif = idResep == null
    private var jobSimpanDraf: Job? = null

    private val _uiState = MutableStateFlow(FormResepUiState())
    val uiState: StateFlow<FormResepUiState> = _uiState.asStateFlow()

    init {
        val resep = idResep?.let(repository::cari)
        if (resep != null) {
            _uiState.value = FormResepUiState(
                nama = resep.nama,
                deskripsi = resep.deskripsi,
                durasiMenit = resep.durasiMenit.toString(),
                porsi = resep.porsi.toString(),
                bahanTeks = resep.daftarBahan.joinToString("\n") { "${it.nama}, ${it.jumlah}, ${it.satuan}, ${it.hargaEstimasi}" },
                alatTeks = resep.daftarAlat.joinToString("\n") { "${it.namaAlat}, ${if (it.wajibAda) "wajib" else "belum"}" },
                fotoBytes = resep.fotoBytes
            )
        } else if (idResep == null) {
            repository.ambilDraf()?.let { draf ->
                _uiState.value = FormResepUiState(
                    nama = draf.nama,
                    deskripsi = draf.deskripsi,
                    durasiMenit = draf.durasiMenit,
                    porsi = draf.porsi,
                    bahanTeks = draf.bahanTeks,
                    alatTeks = draf.alatTeks
                )
            }
        }

        if (idResep == null) {
            jobSimpanDraf = viewModelScope.launch {
                _uiState.drop(1).debounce(500).collect { state ->
                    if (penyimpananDrafAktif) {
                        repository.simpanDraf(
                            FormDraf(state.nama, state.deskripsi, state.durasiMenit, state.porsi, state.bahanTeks, state.alatTeks)
                        )
                    }
                }
            }
        }
    }

    fun ubahNama(v: String) = _uiState.update { it.copy(nama = v, pesan = null) }
    fun ubahDeskripsi(v: String) = _uiState.update { it.copy(deskripsi = v, pesan = null) }
    fun ubahDurasi(v: String) = _uiState.update { it.copy(durasiMenit = v.filter(Char::isDigit)) }
    fun ubahPorsi(v: String) = _uiState.update { it.copy(porsi = v.filter(Char::isDigit)) }
    fun ubahBahan(v: String) = _uiState.update { it.copy(bahanTeks = v) }
    fun ubahAlat(v: String) = _uiState.update { it.copy(alatTeks = v) }
    fun ubahFoto(bytes: ByteArray?) = _uiState.update { it.copy(fotoBytes = bytes, pesanIzinFoto = null) }
    fun fotoDitolak(permanen: Boolean) = _uiState.update {
        it.copy(
            pesanIzinFoto = "Kamera tidak tersedia atau izinnya ditolak. Resep tetap dapat disimpan tanpa foto.",
            izinDitolakPermanen = permanen
        )
    }

    fun simpanResep(onSelesai: (Int) -> Unit = {}) {      
    val s = _uiState.value
    if (!s.bisaSimpan) return

    val dataLama = idResep?.let(repository::cari)
    val idBaru = dataLama?.id ?: repository.idBerikutnya()
    val resepBaru = Resep(
            id = idBaru,
            nama = s.nama.trim(),
            deskripsi = s.deskripsi.trim(),
            durasiMenit = s.durasiMenit.toInt(),
            porsi = s.porsi.toInt(),
            fotoUrl = dataLama?.fotoUrl,
            status = dataLama?.status ?: StatusResep.BelumDicoba,
            daftarBahan = parseBahan(s.bahanTeks),
            daftarAlat = parseAlat(s.alatTeks),
            fotoBytes = s.fotoBytes
    )
    viewModelScope.launch { // TODO: TAMBAHAN REST API
        if (dataLama == null) repository.tambah(resepBaru) else repository.perbarui(resepBaru)
        if (idResep == null) {
            penyimpananDrafAktif = false
            jobSimpanDraf?.cancel()
            repository.hapusDraf()
        }
        _uiState.value = FormResepUiState()
        onSelesai(idBaru)
    }
    viewModelScope.launch {
        runCatching { sumberJaringan.kirim(resepBaru) }
    }
}

    private fun parseBahan(teks: String): List<Bahan> =
        teks.lines()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .mapIndexed { index, baris ->
                val p = baris.split(",").map { it.trim() }
                Bahan(
                    index + 1,
                    p[0],
                    p.getOrNull(1)?.toDoubleOrNull() ?: 1.0,
                    p.getOrNull(2)?.takeIf { it.isNotEmpty() } ?: "buah",
                    p.getOrNull(3)?.toIntOrNull() ?: 0
                )
            }

    private fun parseAlat(teks: String): List<Alat> =
        teks.lines()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .mapIndexed { index, baris ->
                val p = baris.split(",").map { it.trim() }
                val sudahPunya = !p.getOrNull(1).equals("belum", ignoreCase = true)
                Alat(index + 1, p[0], sudahPunya)
            }
}
