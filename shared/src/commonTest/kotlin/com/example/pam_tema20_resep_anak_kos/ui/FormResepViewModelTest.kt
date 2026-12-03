package com.example.pam_tema20_resep_anak_kos.ui

import com.example.pam_tema20_resep_anak_kos.fake.FakeRepositoryResep
import com.example.pam_tema20_resep_anak_kos.fake.FakeSumberResep
import androidx.lifecycle.ViewModelStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

@OptIn(ExperimentalCoroutinesApi::class)
class FormResepViewModelTest {
    @Test fun simpanDiabaikanSaatValidasiGagal() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val repo = FakeRepositoryResep()
            val vm = FormResepViewModel(repository = repo, sumberJaringan = FakeSumberResep())
            val store = ViewModelStore().also { it.put("form", vm) }
            vm.simpanResep()
            advanceUntilIdle()
            assertEquals(0, repo.idBerikutnya() - 1)
            assertFalse(vm.uiState.value.bisaSimpan)
            store.clear()
        } finally { Dispatchers.resetMain() }
    }

    @Test fun menyimpanResepValidKeRepository() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val repo = FakeRepositoryResep()
            val vm = FormResepViewModel(repository = repo, sumberJaringan = FakeSumberResep())
            val store = ViewModelStore().also { it.put("form", vm) }
            vm.ubahNama("Telur Kos")
            vm.ubahDeskripsi("Praktis")
            vm.ubahDurasi("8")
            vm.ubahPorsi("1")
            vm.simpanResep()
            advanceUntilIdle()
            assertEquals("Telur Kos", repo.cari(1)?.nama)
            store.clear()
        } finally { Dispatchers.resetMain() }
    }

    @Test fun inputDurasiDanPorsiMenyaringKarakterNonAngka() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val vm = FormResepViewModel(repository = FakeRepositoryResep(), sumberJaringan = FakeSumberResep())
            val store = ViewModelStore().also { it.put("form", vm) }
            vm.ubahDurasi("1a2")
            vm.ubahPorsi("x3")
            assertEquals("12", vm.uiState.value.durasiMenit)
            assertEquals("3", vm.uiState.value.porsi)
            store.clear()
        } finally { Dispatchers.resetMain() }
    }
}
