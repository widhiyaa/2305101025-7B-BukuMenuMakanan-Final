package com.example.bukumenumakanan

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Menghubungkan halaman dengan layout XML
        setContentView(R.layout.activity_detail)

        // Menghubungkan komponen tampilan
        val tvNama = findViewById<TextView>(R.id.tvDetailNama)
        val tvKategori = findViewById<TextView>(R.id.tvDetailKategori)
        val tvHarga = findViewById<TextView>(R.id.tvDetailHarga)
        val tvDeskripsi = findViewById<TextView>(R.id.tvDetailDeskripsi)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        // Mengambil data menu dari MainActivity
        val nama = intent.getStringExtra("nama_menu") ?: "Nama Menu"
        val kategori = intent.getStringExtra("kategori_menu") ?: "-"
        val harga = intent.getIntExtra("harga_menu", 0)
        val deskripsi = intent.getStringExtra("deskripsi_menu") ?: "-"

        // Menampilkan data pada halaman detail
        tvNama.text = nama
        tvKategori.text = kategori

        tvHarga.text = "Rp${String.format("%,d", harga).replace(',', '.')}"

        tvDeskripsi.text = deskripsi

        // Fungsi tombol kembali
        btnKembali.setOnClickListener {
            finish()
        }
    }
}

