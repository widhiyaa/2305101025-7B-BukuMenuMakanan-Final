package com.example.bukumenumakanan

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FormMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_menu)

        val etNamaMenu = findViewById<EditText>(R.id.etNamaMenu)
        val spKategori = findViewById<Spinner>(R.id.spKategori)
        val etHargaMenu = findViewById<EditText>(R.id.etHargaMenu)
        val etDeskripsiMenu =
            findViewById<EditText>(R.id.etDeskripsiMenu)

        val btnSimpan = findViewById<Button>(R.id.btnSimpanMenu)
        val btnBatal = findViewById<Button>(R.id.btnBatal)

        val daftarKategori = arrayOf("Makanan", "Minuman")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            daftarKategori
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spKategori.adapter = adapter

        btnSimpan.setOnClickListener {
            val nama = etNamaMenu.text.toString().trim()
            val kategori = spKategori.selectedItem.toString()
            val harga = etHargaMenu.text.toString().trim()
            val deskripsi =
                etDeskripsiMenu.text.toString().trim()

            if (nama.isEmpty() || harga.isEmpty() || deskripsi.isEmpty()) {
                Toast.makeText(
                    this,
                    "Semua kolom harus diisi!",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val hargaMenu = harga.toIntOrNull()

            if (hargaMenu == null || hargaMenu <= 0) {
                Toast.makeText(
                    this,
                    "Masukkan harga yang valid!",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val menuBaru = Menu(
                nama = nama,
                kategori = kategori,
                harga = hargaMenu,
                deskripsi = deskripsi
            )

            val database = DatabaseHelper(this)
            val berhasil = database.tambahMenu(menuBaru)

            if (berhasil) {
                Toast.makeText(
                    this,
                    "Menu berhasil disimpan!",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            } else {
                Toast.makeText(
                    this,
                    "Gagal menyimpan menu!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnBatal.setOnClickListener {
            finish()
        }
    }
}
