package com.example.pam_tema20_resep_anak_kos.ui

import com.example.pam_tema20_resep_anak_kos.ai.SaranResep

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val isi: SaranResep) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}
