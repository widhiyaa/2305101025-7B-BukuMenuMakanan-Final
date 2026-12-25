package com.example.bukumenumakanan

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// Data untuk setiap item di keranjang
data class ItemKeranjang(
    val idMenu: Int,
    val nama: String,
    val kategori: String,
    val harga: Int,
    val deskripsi: String,
    val jumlah: Int
)

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "WarungRasa.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {

        // Tabel menu
        val createTableMenu = """
            CREATE TABLE menu (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT NOT NULL,
                kategori TEXT NOT NULL,
                harga INTEGER NOT NULL,
                deskripsi TEXT NOT NULL
            )
        """.trimIndent()

        db.execSQL(createTableMenu)

        // Tabel keranjang
        buatTabelKeranjang(db)
    }

    // Membuat tabel keranjang
    private fun buatTabelKeranjang(db: SQLiteDatabase) {

        val createTableKeranjang = """
            CREATE TABLE IF NOT EXISTS keranjang (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                menu_id INTEGER NOT NULL UNIQUE,
                jumlah INTEGER NOT NULL DEFAULT 1,
                FOREIGN KEY(menu_id) REFERENCES menu(id)
            )
        """.trimIndent()

        db.execSQL(createTableKeranjang)
    }

    // Upgrade database tanpa menghapus data menu
    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        if (oldVersion < 2) {
            buatTabelKeranjang(db)
        }
    }

    // Menambahkan menu baru
    fun tambahMenu(menu: Menu): Boolean {

        val db = writableDatabase

        val values = ContentValues().apply {
            put("nama", menu.nama)
            put("kategori", menu.kategori)
            put("harga", menu.harga)
            put("deskripsi", menu.deskripsi)
        }

        val result = db.insert("menu", null, values)
        db.close()

        return result != -1L
    }

    // Mengambil semua menu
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
                    id = cursor.getInt(0),
                    nama = cursor.getString(1),
                    kategori = cursor.getString(2),
                    harga = cursor.getInt(3),
                    deskripsi = cursor.getString(4)
                )

                daftarMenu.add(menu)

            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()

        return daftarMenu
    }

    // Menambahkan menu ke keranjang
    // Jika menu sudah ada, jumlahnya bertambah satu
    fun tambahKeKeranjang(idMenu: Int): Boolean {

        val db = writableDatabase

        val cursor = db.rawQuery(
            "SELECT jumlah FROM keranjang WHERE menu_id = ?",
            arrayOf(idMenu.toString())
        )

        val values = ContentValues()

        val result: Boolean

        if (cursor.moveToFirst()) {

            val jumlahLama = cursor.getInt(0)

            values.put("jumlah", jumlahLama + 1)

            result = db.update(
                "keranjang",
                values,
                "menu_id = ?",
                arrayOf(idMenu.toString())
            ) > 0

        } else {

            values.put("menu_id", idMenu)
            values.put("jumlah", 1)

            result = db.insert(
                "keranjang",
                null,
                values
            ) != -1L
        }

        cursor.close()
        db.close()

        return result
    }

    // Mengambil semua isi keranjang
    fun ambilKeranjang(): ArrayList<ItemKeranjang> {

        val daftarKeranjang = ArrayList<ItemKeranjang>()
        val db = readableDatabase

        val query = """
            SELECT
                menu.id,
                menu.nama,
                menu.kategori,
                menu.harga,
                menu.deskripsi,
                keranjang.jumlah
            FROM keranjang
            INNER JOIN menu
            ON keranjang.menu_id = menu.id
            ORDER BY keranjang.id DESC
        """.trimIndent()

        val cursor = db.rawQuery(query, null)

        if (cursor.moveToFirst()) {
            do {
                val item = ItemKeranjang(
                    idMenu = cursor.getInt(0),
                    nama = cursor.getString(1),
                    kategori = cursor.getString(2),
                    harga = cursor.getInt(3),
                    deskripsi = cursor.getString(4),
                    jumlah = cursor.getInt(5)
                )

                daftarKeranjang.add(item)

            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()

        return daftarKeranjang
    }

    // Mengubah jumlah pesanan
    fun ubahJumlahKeranjang(
        idMenu: Int,
        jumlahBaru: Int
    ): Boolean {

        if (jumlahBaru <= 0) {
            return hapusDariKeranjang(idMenu)
        }

        val db = writableDatabase

        val values = ContentValues().apply {
            put("jumlah", jumlahBaru)
        }

        val result = db.update(
            "keranjang",
            values,
            "menu_id = ?",
            arrayOf(idMenu.toString())
        )

        db.close()

        return result > 0
    }

    // Menghapus satu menu dari keranjang
    fun hapusDariKeranjang(idMenu: Int): Boolean {

        val db = writableDatabase

        val result = db.delete(
            "keranjang",
            "menu_id = ?",
            arrayOf(idMenu.toString())
        )

        db.close()

        return result > 0
    }

    // Menghitung total belanja
    fun hitungTotalKeranjang(): Int {

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT COALESCE(SUM(menu.harga * keranjang.jumlah), 0)
            FROM keranjang
            INNER JOIN menu
            ON keranjang.menu_id = menu.id
            """.trimIndent(),
            null
        )

        var total = 0

        if (cursor.moveToFirst()) {
            total = cursor.getInt(0)
        }

        cursor.close()
        db.close()

        return total
    }

    // Mengosongkan seluruh keranjang
    fun kosongkanKeranjang(): Boolean {

        val db = writableDatabase

        val result = db.delete(
            "keranjang",
            null,
            null
        )

        db.close()

        return result >= 0
    }
}
