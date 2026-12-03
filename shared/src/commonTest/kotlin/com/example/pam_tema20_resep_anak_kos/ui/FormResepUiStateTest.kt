package com.example.pam_tema20_resep_anak_kos.ui

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FormResepUiStateTest {
    @Test fun defaultTidakBisaDisimpan() { assertFalse(FormResepUiState().bisaSimpan) }
    @Test fun stateValidBisaDisimpan() { assertTrue(FormResepUiState("Nasi", "Enak", "10", "2").bisaSimpan) }
    @Test fun validasiMenolakDurasiNol() { assertFalse(FormResepUiState("Nasi", "Enak", "0", "2").bisaSimpan) }
    @Test fun validasiMenolakPorsiKosong() { assertFalse(FormResepUiState("Nasi", "Enak", "10", "").bisaSimpan) }
}
