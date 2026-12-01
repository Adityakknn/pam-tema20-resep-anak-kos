package com.example.pam_tema20_resep_anak_kos.db

import app.cash.sqldelight.db.SqlDriver

expect class DriverFactory() {
    fun createDriver(): SqlDriver
}
