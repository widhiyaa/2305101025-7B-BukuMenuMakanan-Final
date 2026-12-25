package com.example.bukumenumakanan

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "WarungRasa.db", null, 3) {

    // Membuat tabel menu pertama kali
    override fun onCreate(db: SQLiteDatabase) {

        val createTable = """
            CREATE TABLE menu (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT NOT NULL,
                kategori TEXT NOT NULL,
                harga INTEGER NOT NULL,
                deskripsi TEXT NOT NULL,
                gambar TEXT NOT NULL DEFAULT ''
            )
        """.trimIndent()

        db.execSQL(createTable)
    }

    // Memperbarui database
    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS menu")
        onCreate(db)
    }

    // Menambahkan menu baru
    fun tambahMenu(menu: Menu): Boolean {

        val db = writableDatabase

        val values = ContentValues().apply {
            put("nama", menu.nama)
            put("kategori", menu.kategori)
            put("harga", menu.harga)
            put("deskripsi", menu.deskripsi)
            put("gambar", "")
        }

        val result = db.insert("menu", null, values)

        db.close()

        return result != -1L
    }

    // Mengambil semua menu dari database
    fun ambilSemuaMenu(): ArrayList<Menu> {

        val daftarMenu = ArrayList<Menu>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM menu ORDER BY id DESC",
            null
        )

        if (cursor.moveToFirst()) {

            do {

                val menu = Menu(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    nama = cursor.getString(cursor.getColumnIndexOrThrow("nama")),
                    kategori = cursor.getString(cursor.getColumnIndexOrThrow("kategori")),
                    harga = cursor.getInt(cursor.getColumnIndexOrThrow("harga")),
                    deskripsi = cursor.getString(cursor.getColumnIndexOrThrow("deskripsi"))
                )

                daftarMenu.add(menu)

            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()

        return daftarMenu
    }
}
