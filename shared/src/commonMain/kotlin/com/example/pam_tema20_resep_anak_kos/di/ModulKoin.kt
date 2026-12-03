package com.example.pam_tema20_resep_anak_kos.di

import com.example.pam_tema20_resep_anak_kos.ai.AsistenGemini
import com.example.pam_tema20_resep_anak_kos.ai.AsistenPalsu
import com.example.pam_tema20_resep_anak_kos.ai.AsistenResep
import com.example.pam_tema20_resep_anak_kos.data.RepositoryResep
import com.example.pam_tema20_resep_anak_kos.data.ResepRepository
import com.example.pam_tema20_resep_anak_kos.data.SumberDataResep
import com.example.pam_tema20_resep_anak_kos.data.SumberResepJaringan
import com.example.pam_tema20_resep_anak_kos.ui.AsistenViewModel
import com.example.pam_tema20_resep_anak_kos.ui.DaftarResepViewModel
import com.example.pam_tema20_resep_anak_kos.ui.DetailViewModel
import com.example.pam_tema20_resep_anak_kos.ui.FormResepViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

// TODO: TAMBAHAN KOIN & TEST
fun modulData(geminiApiKey: String = "") = module {
    single<RepositoryResep> { ResepRepository }
    single<SumberDataResep> { SumberResepJaringan() }
    single<AsistenResep> {
        if (geminiApiKey.isBlank()) AsistenPalsu() else AsistenGemini(geminiApiKey)
    }
}

// TODO: TAMBAHAN KOIN & TEST
val modulUi = module {
    viewModel { DaftarResepViewModel(get(), get()) }
    viewModel { (id: Int) -> DetailViewModel(id, get()) }
    viewModel { (id: Int?) -> FormResepViewModel(id, get(), get()) }
    viewModel { AsistenViewModel(get()) }
}
