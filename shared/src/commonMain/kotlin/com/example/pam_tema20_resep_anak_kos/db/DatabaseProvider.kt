package com.example.pam_tema20_resep_anak_kos.db

object DatabaseProvider {
    val database: ResepDb by lazy {
        ResepDb(DriverFactory().createDriver())
    }
}
