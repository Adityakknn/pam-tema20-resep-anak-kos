package com.example.pam_tema20_resep_anak_kos.ui

import com.example.pam_tema20_resep_anak_kos.fake.FakeSumberAsistenAi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {
    @Test fun permintaanKosongTidakMengubahState() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val vm = AsistenViewModel(FakeSumberAsistenAi())
            vm.mintaSaran("  ")
            advanceUntilIdle()
            assertEquals(AsistenUiState.Kosong, vm.uiState.value)
        } finally { Dispatchers.resetMain() }
    }

    @Test fun permintaanBerhasilMemunculkanSaran() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val fake = FakeSumberAsistenAi().apply { delayMillis = 100 }
            val vm = AsistenViewModel(fake)
            vm.mintaSaran("telur dan nasi")
            runCurrent()
            assertEquals(AsistenUiState.Memuat, vm.uiState.value)
            advanceUntilIdle()
            assertIs<AsistenUiState.Saran>(vm.uiState.value)
            assertEquals("telur dan nasi", fake.pertanyaanTerakhir)
        } finally { Dispatchers.resetMain() }
    }

    @Test fun kegagalanMemunculkanStateGagal() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val fake = FakeSumberAsistenAi().apply { harusGagal = true }
            val vm = AsistenViewModel(fake)
            vm.mintaSaran("telur")
            advanceUntilIdle()
            assertIs<AsistenUiState.Gagal>(vm.uiState.value)
        } finally { Dispatchers.resetMain() }
    }
}
