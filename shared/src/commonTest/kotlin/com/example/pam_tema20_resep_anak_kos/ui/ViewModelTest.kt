package com.example.pam_tema20_resep_anak_kos.ui

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.*

@OptIn(ExperimentalCoroutinesApi::class)
class ViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    @BeforeTest fun setup() { Dispatchers.setMain(dispatcher) }
    @AfterTest fun tearDown() { Dispatchers.resetMain() }

    @Test fun formNamaBerubah() { val vm = FormResepViewModel(42, FakeFormResepStore()); vm.ubahNama("Omelet"); assertEquals("Omelet", vm.uiState.value.nama) }
    @Test fun formDurasiHanyaAngka() { val vm = FormResepViewModel(42, FakeFormResepStore()); vm.ubahDurasi("1a5"); assertEquals("15", vm.uiState.value.durasiMenit) }
    @Test fun formTidakMenyimpanSaatTidakValid() { val vm = FormResepViewModel(42, FakeFormResepStore()); vm.simpanResep(); assertFalse(vm.uiState.value.bisaSimpan) }

    @Test fun asistenStateMemuatLaluSaran() = runTest(dispatcher) {
        val fake = FakeSumberAsistenAi().apply { jedaMillis = 1 }; val vm = AsistenViewModel(fake)
        vm.mintaSaran("telur"); runCurrent(); assertEquals(AsistenUiState.Memuat, vm.uiState.value)
        advanceUntilIdle(); assertIs<AsistenUiState.Saran>(vm.uiState.value)
    }
    @Test fun asistenStateGagalSaatFakeGagal() = runTest(dispatcher) {
        val fake = FakeSumberAsistenAi().apply { harusGagal = true }; val vm = AsistenViewModel(fake)
        vm.mintaSaran("telur"); advanceUntilIdle(); assertIs<AsistenUiState.Gagal>(vm.uiState.value)
    }
    @Test fun asistenAbaikanMengosongkanState() = runTest(dispatcher) {
        val vm = AsistenViewModel(FakeSumberAsistenAi()); vm.mintaSaran("telur"); advanceUntilIdle(); vm.abaikan()
        assertEquals(AsistenUiState.Kosong, vm.uiState.value)
    }
}
