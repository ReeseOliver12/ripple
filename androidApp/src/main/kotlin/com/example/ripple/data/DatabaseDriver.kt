package com.example.ripple.data

import android.content.Context
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.ripple.data.db.RippleDatabase
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory

private const val DATABASE_NAME = "ripple.db"

/** Opens the encrypted database. SQLDelight creates or migrates it on first use. */
fun openEncryptedDatabase(context: Context): SqlDriver {
    System.loadLibrary("sqlcipher")
    val key = DatabaseKey(context)
    val passphrase = key.load() ?: run {
        // The Keystore key is gone, so the old file can never be opened again.
        context.deleteDatabase(DATABASE_NAME)
        key.create()
    }
    val driver = AndroidSqliteDriver(
        schema = RippleDatabase.Schema,
        context = context,
        name = DATABASE_NAME,
        factory = SupportOpenHelperFactory(passphrase),
    )
    // Overwrite deleted rows with zeros.
    driver.executeQuery(
        identifier = null,
        sql = "PRAGMA secure_delete = ON",
        mapper = { cursor -> QueryResult.Value(cursor.next().value) },
        parameters = 0,
    )
    return driver
}
