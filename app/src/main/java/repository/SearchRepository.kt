package com.shah.electoralfinder.repository

import android.content.Context
import com.shah.electoralfinder.database.DatabaseHelper
import com.shah.electoralfinder.model.ElectoralArea

class SearchRepository(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    // تمام ریکارڈ حاصل کریں
    fun getAllAreas(): List<ElectoralArea> {

        val list = mutableListOf<ElectoralArea>()

        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT
                sno,
                english_name,
                urdu_name,
                male_voters,
                female_voters,
                total_voters,
                ucs_name,
                wards_name,
                block_code,
                patwar_circle
            FROM electoral_areas
            ORDER BY english_name ASC
            """.trimIndent(),
            null
        )

        while (cursor.moveToNext()) {

            list.add(
                ElectoralArea(
                    sno = cursor.getInt(0),
                    areaEnglish = cursor.getString(1),
                    areaUrdu = cursor.getString(2),
                    maleVoters = cursor.getInt(3),
                    femaleVoters = cursor.getInt(4),
                    totalVoters = cursor.getInt(5),
                    ucsName = cursor.getString(6),
                    wardsName = cursor.getString(7),
                    blockCode = cursor.getString(8),
                    patwarCircle = cursor.getString(9)
                )
            )
        }

        cursor.close()
        db.close()

        return list
    }

    // سرچ فنکشن
    fun searchAreas(query: String): List<ElectoralArea> {

        val list = mutableListOf<ElectoralArea>()

        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT
                sno,
                english_name,
                urdu_name,
                male_voters,
                female_voters,
                total_voters,
                ucs_name,
                wards_name,
                block_code,
                patwar_circle
            FROM electoral_areas
            WHERE english_name LIKE ?
               OR urdu_name LIKE ?
               OR ucs_name LIKE ?
               OR wards_name LIKE ?
               OR block_code LIKE ?
               OR patwar_circle LIKE ?
            ORDER BY english_name ASC
            """.trimIndent(),
            arrayOf(
                "%$query%",
                "%$query%",
                "%$query%",
                "%$query%",
                "%$query%",
                "%$query%"
            )
        )

        while (cursor.moveToNext()) {

            list.add(
                ElectoralArea(
                    sno = cursor.getInt(0),
                    areaEnglish = cursor.getString(1),
                    areaUrdu = cursor.getString(2),
                    maleVoters = cursor.getInt(3),
                    femaleVoters = cursor.getInt(4),
                    totalVoters = cursor.getInt(5),
                    ucsName = cursor.getString(6),
                    wardsName = cursor.getString(7),
                    blockCode = cursor.getString(8),
                    patwarCircle = cursor.getString(9)
                )
            )
        }

        cursor.close()
        db.close()

        return list
    }
}