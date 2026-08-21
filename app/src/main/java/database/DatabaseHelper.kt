package com.shah.electoralfinder.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        // Database پہلے سے assets سے کاپی ہوگی، اس لیے یہاں کچھ نہیں کرنا۔
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // فی الحال کوئی Upgrade Logic نہیں۔
    }

    companion object {
        private const val DATABASE_NAME = "electoral.db"
        private const val DATABASE_VERSION = 1
    }
}