package com.example.pam_tema20_resep_anak_kos.db

import android.content.Context
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import app.cash.sqldelight.db.SqlDriver

object AndroidDatabaseContext {
    lateinit var context: Context
        private set

    fun initialize(context: Context) {
        this.context = context.applicationContext
    }

    fun requireContext(): Context {
        check(::context.isInitialized) {
            "AndroidDatabaseContext must be initialized before creating ResepDb"
        }
        return context
    }
}

actual class DriverFactory actual constructor() {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(ResepDb.Schema, AndroidDatabaseContext.requireContext(), "resep.db")
    }
}
