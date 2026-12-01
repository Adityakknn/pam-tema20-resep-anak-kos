package com.example.pam_tema20_resep_anak_kos.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_tema20_resep_anak_kos.data.ResepRepository
import com.example.pam_tema20_resep_anak_kos.data.SumberResepJaringan
import com.example.pam_tema20_resep_anak_kos.model.Resep
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DaftarResepViewModel(private val sumber: SumberResepJaringan = SumberResepJaringan()) : ViewModel() {
    val resep: StateFlow<List<Resep>> = ResepRepository.pantauSemua().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan: StateFlow<String?> = _pesan.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                ResepRepository.inisialisasi()
                segarkanSekarang()
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _pesan.value = "Offline. Menampilkan data terakhir."
            }
        }
    }

    fun muatUlang() {
        viewModelScope.launch {
            try {
                segarkanSekarang()
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _pesan.value = "Offline. Menampilkan data terakhir."
            }
        }
    }

    private suspend fun segarkanSekarang() {
        ResepRepository.segarkan(sumber)
        _pesan.value = null
    }
}
