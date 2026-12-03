package com.example.pam_tema20_resep_anak_kos.di

import com.example.pam_tema20_resep_anak_kos.data.ResepApi
import com.example.pam_tema20_resep_anak_kos.data.ResepRepository
import com.example.pam_tema20_resep_anak_kos.data.SumberResepJaringan
import com.example.pam_tema20_resep_anak_kos.ui.DetailViewModel
import com.example.pam_tema20_resep_anak_kos.ui.DaftarResepViewModel
import com.example.pam_tema20_resep_anak_kos.ui.FormResepViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

// TODO: TAMBAHAN KOIN & TEST
val modulData = module {
    single { ResepApi() }
    single { SumberResepJaringan(get()) }
}

// TODO: TAMBAHAN KOIN & TEST
val modulUi = module {
    viewModel { DaftarResepViewModel(get()) }
    viewModel { (id: Int?) -> DetailViewModel(id ?: 0, ResepRepository) }
    viewModel { (id: Int?) -> FormResepViewModel(id) }
}
