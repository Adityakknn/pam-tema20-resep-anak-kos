package com.example.pam_tema20_resep_anak_kos.data

import com.example.pam_tema20_resep_anak_kos.model.Resep
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

object ResepRepository {
    private val _daftar = MutableStateFlow<List<Resep>>(dataContoh)
    val daftar: StateFlow<List<Resep>> = _daftar.asStateFlow()

    fun tambah(resep: Resep) {
        _daftar.update { it + resep }
    }

    fun gantiSemua(resep: List<Resep>) {
        _daftar.value = resep
    }

    fun perbarui(resep: Resep) {
        _daftar.update { daftar -> daftar.map { if (it.id == resep.id) resep else it } }
    }

    fun idBerikutnya(): Int = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1
    
    fun pantau(id: Int): Flow<Resep?> =
        daftar.map { list -> list.find { it.id == id } }
}
