package com.example.pam_tema20_resep_anak_kos.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver

actual class DriverFactory actual constructor() {
    actual fun createDriver(): SqlDriver = NativeSqliteDriver(ResepDb.Schema, "resep.db")
}
