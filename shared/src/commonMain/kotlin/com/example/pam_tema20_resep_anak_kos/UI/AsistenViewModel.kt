package com.example.pam_tema20_resep_anak_kos.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_tema20_resep_anak_kos.ai.AsistenResep
import com.example.pam_tema20_resep_anak_kos.ai.SaranResep
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// TODO: TAMBAHAN KOIN & TEST
class AsistenViewModel(private val asisten: AsistenResep) : ViewModel() {
    private val _uiState = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val uiState = _uiState.asStateFlow()

    fun mintaSaran(isi: String) {
        if (isi.isBlank() || _uiState.value == AsistenUiState.Memuat) return
        viewModelScope.launch {
            _uiState.value = AsistenUiState.Memuat
            asisten.sarankan(isi).onSuccess { _uiState.value = AsistenUiState.Saran(it) }
                .onFailure {
                    println("Asisten resep gagal: ${it.message}")
                    _uiState.value = AsistenUiState.Gagal("Saran belum bisa dibuat. Coba lagi.")
                }
        }
    }

    fun ubahSaran(ubah: (SaranResep) -> SaranResep) {
        val sekarang = _uiState.value
        if (sekarang is AsistenUiState.Saran) _uiState.value = AsistenUiState.Saran(ubah(sekarang.isi))
    }

    fun abaikan() { _uiState.value = AsistenUiState.Kosong }
}
