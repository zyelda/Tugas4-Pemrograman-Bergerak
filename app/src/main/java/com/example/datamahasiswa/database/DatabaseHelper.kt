package com.example.datamahasiswa.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.datamahasiswa.model.Mahasiswa

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME    = "mahasiswa.db"
        const val DATABASE_VERSION = 1

        const val TABLE_NAME  = "mahasiswa"
        const val COL_ID      = "id"
        const val COL_NIM     = "nim"
        const val COL_NAMA    = "nama"
        const val COL_JURUSAN = "jurusan"
        const val COL_ANGKATAN = "angkatan"
        const val COL_EMAIL   = "email"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID       INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NIM      TEXT NOT NULL,
                $COL_NAMA     TEXT NOT NULL,
                $COL_JURUSAN  TEXT NOT NULL,
                $COL_ANGKATAN TEXT NOT NULL,
                $COL_EMAIL    TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // CREATE — insert mahasiswa baru
    fun insertMahasiswa(mahasiswa: Mahasiswa): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NIM,      mahasiswa.nim)
            put(COL_NAMA,     mahasiswa.nama)
            put(COL_JURUSAN,  mahasiswa.jurusan)
            put(COL_ANGKATAN, mahasiswa.angkatan)
            put(COL_EMAIL,    mahasiswa.email)
        }
        val result = db.insert(TABLE_NAME, null, values)
        db.close()
        return result
    }

    // READ — ambil semua data mahasiswa
    fun getAllMahasiswa(): List<Mahasiswa> {
        val list = mutableListOf<Mahasiswa>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME ORDER BY $COL_ID DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val mahasiswa = Mahasiswa(
                    id       = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    nim      = cursor.getString(cursor.getColumnIndexOrThrow(COL_NIM)),
                    nama     = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAMA)),
                    jurusan  = cursor.getString(cursor.getColumnIndexOrThrow(COL_JURUSAN)),
                    angkatan = cursor.getString(cursor.getColumnIndexOrThrow(COL_ANGKATAN)),
                    email    = cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL))
                )
                list.add(mahasiswa)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return list
    }

    // READ — cek apakah NIM sudah terdaftar
    fun isNimExist(nim: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_NAME WHERE $COL_NIM = ?", arrayOf(nim)
        )
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }
}
