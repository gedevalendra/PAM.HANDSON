package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File

private const val DATABASE_FILE_NAME = "catatan.db"

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val databaseFile = File(DATABASE_FILE_NAME).absoluteFile
        val databaseBaru = !databaseFile.exists()
        val databasePath = databaseFile.path.replace('\\', '/')
        val driver: SqlDriver = JdbcSqliteDriver("jdbc:sqlite:$databasePath")

        // Driver JDBC tidak membuat skema secara otomatis. Skema hanya dibuat
        // untuk file baru agar data lama tetap tersedia pada restart berikutnya.
        if (databaseBaru) {
            AppDatabase.Schema.create(driver)
        }

        return driver
    }
}
