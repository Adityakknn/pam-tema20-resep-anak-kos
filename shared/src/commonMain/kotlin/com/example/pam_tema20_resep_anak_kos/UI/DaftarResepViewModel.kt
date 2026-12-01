package com.example.pam_tema20_resep_anak_kos.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_tema20_resep_anak_kos.data.SumberResepJaringan
import com.example.pam_tema20_resep_anak_kos.data.ResepRepository // TODO: TAMBAHAN REST API
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DaftarResepViewModel(private val sumber: SumberResepJaringan = SumberResepJaringan()) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    init { muatUlang() }

    fun muatUlang() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            try {
                val resep = sumber.ambilDaftar()
                ResepRepository.gantiSemua(resep) // TODO: TAMBAHAN REST API
                _uiState.value = DaftarUiState.Berhasil(resep)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = DaftarUiState.Gagal(e.message ?: "Tidak dapat memuat resep")
            }
        }
    }
}
