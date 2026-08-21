package com.shah.electoralfinder

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

class UpdateManager(private val context: Context) {

    fun checkForUpdate() {

        // یہاں بعد میں ہماری online version information آئے گی
        Toast.makeText(
            context,
            "Update system is ready",
            Toast.LENGTH_LONG
        ).show()
    }

    fun openUpdate(url: String) {

        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse(url)
        )

        context.startActivity(intent)
    }
}