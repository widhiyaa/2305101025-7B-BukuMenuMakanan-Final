package com.example.bukumenumakanan

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class KeranjangActivity : AppCompatActivity() {

    private lateinit var database: DatabaseHelper
    private lateinit var containerKeranjang: LinearLayout
    private lateinit var tvTotalKeranjang: TextView
    private lateinit var btnKosongkan: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_keranjang)

        database = DatabaseHelper(this)

        containerKeranjang = findViewById(R.id.containerKeranjang)
        tvTotalKeranjang = findViewById(R.id.tvTotalKeranjang)
        btnKosongkan = findViewById(R.id.btnKosongkanKeranjang)

        findViewById<Button>(R.id.btnKembaliKeranjang)
            .setOnClickListener {
                finish()
            }

        btnKosongkan.setOnClickListener {
            database.kosongkanKeranjang()
            tampilkanKeranjang()
            Toast.makeText(
                this,
                "Keranjang berhasil dikosongkan",
                Toast.LENGTH_SHORT
            ).show()
        }

        tampilkanKeranjang()
    }

    override fun onResume() {
        super.onResume()

        if (::database.isInitialized) {
            tampilkanKeranjang()
        }
    }

    private fun formatRupiah(angka: Int): String {
        val format = NumberFormat.getCurrencyInstance(
            Locale("id", "ID")
        )
        return format.format(angka)
    }

    private fun tampilkanKeranjang() {

        containerKeranjang.removeAllViews()

        val daftar = database.ambilKeranjang()

        if (daftar.isEmpty()) {
            val kosong = TextView(this).apply {
                text = "Keranjang masih kosong.\nYuk, pilih menu favoritmu!"
                textSize = 16f
                setTextColor(android.graphics.Color.GRAY)
                gravity = Gravity.CENTER
                setPadding(16, 35, 16, 35)
            }

            containerKeranjang.addView(kosong)
        }

        for (item in daftar) {

            val kartu = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 16, 16, 16)
                setBackgroundColor(
                    android.graphics.Color.WHITE
                )

                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.bottomMargin = 14
                layoutParams = params
            }

            val nama = TextView(this).apply {
                text = item.nama
                textSize = 18f
                setTextColor(
                    android.graphics.Color.rgb(93, 64, 55)
                )
                setTypeface(null, android.graphics.Typeface.BOLD)
            }

            val kategori = TextView(this).apply {
                text = item.kategori
                textSize = 13f
                setTextColor(
                    android.graphics.Color.DKGRAY
                )
            }

            val harga = TextView(this).apply {
                text = "Harga: ${formatRupiah(item.harga)}"
                textSize = 14f
                setTextColor(
                    android.graphics.Color.DKGRAY
                )
            }

            val jumlah = TextView(this).apply {
                text = "Jumlah: ${item.jumlah}"
                textSize = 15f
                setTextColor(
                    android.graphics.Color.rgb(160, 82, 45)
                )
            }

            val subtotal = TextView(this).apply {
                text = "Subtotal: ${
                    formatRupiah(item.harga * item.jumlah)
                }"
                textSize = 16f
                setTextColor(
                    android.graphics.Color.rgb(139, 69, 19)
                )
                setTypeface(null, android.graphics.Typeface.BOLD)
            }

            val tombol = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }

            val btnKurang = Button(this).apply {
                text = "-"
                setOnClickListener {
                    database.ubahJumlahKeranjang(
                        item.idMenu,
                        item.jumlah - 1
                    )
                    tampilkanKeranjang()
                }
            }

            val btnTambah = Button(this).apply {
                text = "+"
                setOnClickListener {
                    database.ubahJumlahKeranjang(
                        item.idMenu,
                        item.jumlah + 1
                    )
                    tampilkanKeranjang()
                }
            }

            val btnHapus = Button(this).apply {
                text = "Hapus"
                setOnClickListener {
                    database.hapusDariKeranjang(item.idMenu)
                    tampilkanKeranjang()

                    Toast.makeText(
                        this@KeranjangActivity,
                        "Menu dihapus dari keranjang",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            tombol.addView(btnKurang)
            tombol.addView(btnTambah)
            tombol.addView(btnHapus)

            kartu.addView(nama)
            kartu.addView(kategori)
            kartu.addView(harga)
            kartu.addView(jumlah)
            kartu.addView(subtotal)
            kartu.addView(tombol)

            containerKeranjang.addView(kartu)
        }

        val total = database.hitungTotalKeranjang()
        tvTotalKeranjang.text = "Total: ${formatRupiah(total)}"
    }
}
