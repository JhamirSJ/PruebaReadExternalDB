package com.example.prueba.data

import android.database.sqlite.SQLiteDatabase
import java.io.File

class DataContext(private val dbPath: String) {

    fun db(): SQLiteDatabase {
        val file = File(dbPath)
        if (!file.exists()) {
            throw IllegalStateException("No existe la base de datos en: $dbPath")
        }
        return SQLiteDatabase.openDatabase(
            file.absolutePath,
            null,
            SQLiteDatabase.OPEN_READWRITE
        )
    }

    fun testQuery() {
        val db = db()
        val cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null)
        while (cursor.moveToNext()) {
            val tableName = cursor.getString(0)
            println("Tabla encontrada: $tableName")
        }
        cursor.close()
        db.close()
    }
}
