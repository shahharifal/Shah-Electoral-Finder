package com.shah.electoralfinder.database

import android.content.Context
import java.io.FileOutputStream

class DatabaseCopyHelper(private val context: Context) {

    private val databaseName = "electoral.db"

    fun copyDatabase() {

        val dbFile = context.getDatabasePath(databaseName)

        // Database folder موجود نہ ہو تو بنائیں
        dbFile.parentFile?.mkdirs()

        // پرانی database delete کریں
        if (dbFile.exists()) {
            dbFile.delete()
        }

        // Assets سے نئی database copy کریں
        context.assets.open(databaseName).use { input ->

            FileOutputStream(dbFile).use { output ->

                input.copyTo(output)

                output.flush()
            }
        }
    }
}