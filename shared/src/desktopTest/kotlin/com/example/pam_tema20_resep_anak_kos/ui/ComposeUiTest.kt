package com.example.pam_tema20_resep_anak_kos.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.v2.runComposeUiTest
import com.example.pam_tema20_resep_anak_kos.di.modulData
import com.example.pam_tema20_resep_anak_kos.di.modulUi
import com.example.pam_tema20_resep_anak_kos.di.modulUji
import com.example.pam_tema20_resep_anak_kos.ui.FormResepScreen
import com.example.pam_tema20_resep_anak_kos.ui.LayarUtama
import org.koin.compose.KoinApplication
import kotlin.test.Test

class ComposeUiTest {
    @OptIn(ExperimentalTestApi::class)
    @Test fun formMenerimaInputDanMenyimpanResep() = runComposeUiTest {
        setContent {
            KoinApplication(application = { modules(modulData(), modulUi, modulUji()) }) {
                FormResepScreen()
            }
        }
        onNodeWithText("Nama Resep").performTextInput("Telur Uji")
        onNodeWithText("Deskripsi").performTextInput("Mudah dibuat")
        onNodeWithText("Simpan Resep").assertIsNotEnabled()
        onNodeWithText("Durasi (Menit)").performTextInput("10")
        onNodeWithText("Porsi").performTextInput("1")
        onNodeWithText("Simpan Resep").assertIsEnabled().performClick()
        waitForIdle()
        onNodeWithText("Simpan Resep").assertExists()
    }

    @OptIn(ExperimentalTestApi::class)
    @Test fun daftarMemperlihatkanDataDanAksiCobaLagi() = runComposeUiTest {
        var dicobaLagi = false
        setContent {
            LayarUtama(
                semua = listOf(
                    com.example.pam_tema20_resep_anak_kos.model.Resep(
                        1, "Telur Uji", "Resep singkat", 8, 1, null,
                        com.example.pam_tema20_resep_anak_kos.model.StatusResep.BelumDicoba,
                        emptyList(), emptyList()
                    )
                ),
                pesanOffline = "Offline. Menampilkan data terakhir.",
                cobaLagi = { dicobaLagi = true }
            )
        }
        onNodeWithText("Telur Uji").assertExists()
        onNodeWithText("Coba lagi").performClick()
        assert(dicobaLagi)
    }

    @OptIn(ExperimentalTestApi::class)
    @Test fun asistenMenerimaPromptDanMenampilkanSaran() = runComposeUiTest {
        setContent {
            KoinApplication(application = { modules(modulData(), modulUi, modulUji()) }) {
                FormResepScreen()
            }
        }
        onAllNodes(hasSetTextAction())[0].performTextInput("telur dan nasi")
        onNodeWithText("Minta saran").performClick()
        waitUntil(timeoutMillis = 5_000) { onAllNodes(hasText("Saran AI")).fetchSemanticsNodes().isNotEmpty() }
        onNodeWithText("Saran AI").assertExists()
    }
}
