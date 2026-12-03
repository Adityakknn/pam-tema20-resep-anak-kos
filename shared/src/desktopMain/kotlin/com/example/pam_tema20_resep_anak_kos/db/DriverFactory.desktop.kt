package com.example.pam_tema20_resep_anak_kos.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver

// TODO: TAMBAHAN KOIN & TEST
actual class DriverFactory actual constructor() {
    actual fun createDriver(): SqlDriver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY).also {
        ResepDb.Schema.create(it)
    }
}
