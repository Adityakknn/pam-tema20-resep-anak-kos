package com.example.pam_tema20_resep_anak_kos.ui

import com.example.pam_tema20_resep_anak_kos.ai.AsistenResep
import com.example.pam_tema20_resep_anak_kos.di.modulUji
import com.example.pam_tema20_resep_anak_kos.fake.FakeSumberAsistenAi
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import kotlin.test.Test
import kotlin.test.assertIs

class KoinModuleTest : KoinTest {
    @Test fun modulUjiMendaftarkanFakeAi() {
        val app = startKoin { modules(modulUji()) }
        try {
            assertIs<FakeSumberAsistenAi>(app.koin.get<AsistenResep>())
        } finally {
            stopKoin()
        }
    }
}
