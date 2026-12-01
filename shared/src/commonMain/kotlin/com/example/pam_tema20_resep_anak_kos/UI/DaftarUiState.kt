package com.example.pam_tema20_resep_anak_kos.ui

import com.example.pam_tema20_resep_anak_kos.model.Resep

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val data: List<Resep>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
