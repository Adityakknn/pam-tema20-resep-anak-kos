package com.example.pam_tema20_resep_anak_kos.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.runComposeUiTest
import com.example.pam_tema20_resep_anak_kos.di.modulData
import com.example.pam_tema20_resep_anak_kos.di.modulUi
import com.example.pam_tema20_resep_anak_kos.model.Resep
import com.example.pam_tema20_resep_anak_kos.model.StatusResep
import org.koin.compose.KoinApplication
import kotlin.test.Test

class LayarComposeTest {
    @Test fun formMemvalidasiInput() = runComposeUiTest {
        setContent { KoinApplication(application = { modules(modulData, modulUi, modulUji) }) { FormResepScreen(asisten = FakeSumberAsistenAi()) } }
        onNodeWithText("Nama Resep").performTextInput("Nasi telur")
        onNodeWithText("Deskripsi").performTextInput("Menu sederhana")
        onNodeWithText("Durasi (Menit)").performTextInput("10")
        onNodeWithText("Porsi").performTextInput("1")
        onNodeWithText("Simpan Resep").assertIsEnabled().performClick()
        onNodeWithText("Nama Resep").assertExists()
    }

    @Test fun daftarMenampilkanDataDanPesanGagal() = runComposeUiTest {
        val resep = Resep(1, "Nasi Goreng", "Praktis", 10, 1, null, StatusResep.BelumDicoba, emptyList(), emptyList())
        setContent { LayarUtama(semua = listOf(resep), pesanOffline = "Gagal memuat data") }
        onNodeWithText("Nasi Goreng").assertExists()
        onNodeWithText("Gagal memuat data").assertExists()
        onNodeWithText("Coba lagi").assertExists()
    }

    @Test fun layarAiMemintaSaranDanMenampilkanRespons() = runComposeUiTest {
        setContent { KoinApplication(application = { modules(modulData, modulUi, modulUji) }) { FormResepScreen(asisten = FakeSumberAsistenAi()) } }
        onNodeWithText("Contoh: telur 2, nasi sisa, rice cooker, budget 10 ribu").performTextInput("telur")
        onNodeWithText("Minta saran").performClick()
        waitForIdle()
        onNodeWithText("Saran AI").assertExists()
        onNodeWithText("Nasi telur").assertExists()
    }
}
