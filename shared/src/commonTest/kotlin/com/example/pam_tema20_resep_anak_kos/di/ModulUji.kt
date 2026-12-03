package com.example.pam_tema20_resep_anak_kos.di

import com.example.pam_tema20_resep_anak_kos.fake.FakeRepositoryResep
import com.example.pam_tema20_resep_anak_kos.fake.FakeSumberAsistenAi
import com.example.pam_tema20_resep_anak_kos.fake.FakeSumberResep
import com.example.pam_tema20_resep_anak_kos.ai.AsistenResep
import com.example.pam_tema20_resep_anak_kos.data.RepositoryResep
import com.example.pam_tema20_resep_anak_kos.data.SumberDataResep
import org.koin.dsl.module

// TODO: TAMBAHAN KOIN & TEST
fun modulUji() = module {
    single<RepositoryResep> { FakeRepositoryResep() }
    single<SumberDataResep> { FakeSumberResep() }
    single<AsistenResep> { FakeSumberAsistenAi() }
}
