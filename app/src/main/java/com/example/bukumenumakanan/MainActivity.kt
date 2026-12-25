package com.example.bukumenumakanan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var database: DatabaseHelper
    private lateinit var containerMenu: LinearLayout

    private var kategoriAktif = "Semua"

    // Daftar nama menu yang sesuai dengan 25 foto
    private val namaMenuFoto = listOf(
        "Nasi Goreng",
        "Mie Goreng",
        "Ayam Geprek",
        "Ayam Crispy",
        "Ayam Bakar",
        "Soto Ayam",
        "Bakso",
        "Sop Ayam",
        "Rawon",
        "Rendang",
        "Gado-Gado",
        "Pecel",
        "Nasi Uduk",
        "Nasi Padang",
        "Mie Ayam",
        "Es Teh Manis",
        "Es Teh Tawar",
        "Es Jeruk",
        "Es Alpukat",
        "Es Milo",
        "Es Cappuccino",
        "Jus Mangga",
        "Jus Strawberry",
        "Es Soda Gembira",
        "Es Lemon Tea"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        database = DatabaseHelper(this)
        containerMenu = findViewById(R.id.containerMenu)

        isiMenuNusantara()

        findViewById<Button>(R.id.btnSemua).setOnClickListener {
            kategoriAktif = "Semua"
            muatMenuDariDatabase()
        }

        findViewById<Button>(R.id.btnMakanan).setOnClickListener {
            kategoriAktif = "Makanan"
            muatMenuDariDatabase()
        }

        findViewById<Button>(R.id.btnMinuman).setOnClickListener {
            kategoriAktif = "Minuman"
            muatMenuDariDatabase()
        }

        findViewById<Button>(R.id.btnTambah).setOnClickListener {
            startActivity(
                Intent(this, FormMenuActivity::class.java)
            )
        }

        findViewById<Button>(R.id.btnLihatKeranjang)
            .setOnClickListener {
                try {
                    startActivity(
                        Intent(this, KeranjangActivity::class.java)
                    )
                } catch (e: Exception) {
                    Toast.makeText(
                        this,
                        "Gagal membuka keranjang: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

        muatMenuDariDatabase()
    }

    override fun onResume() {
        super.onResume()

        if (::database.isInitialized) {
            muatMenuDariDatabase()
        }
    }

    private fun isiMenuNusantara() {

        val daftarMenuAwal = listOf(

            // 15 MENU MAKANAN
            Menu(0, "Nasi Goreng", "Makanan", 15000,
                "Nasi goreng spesial dengan telur dan bumbu pilihan."),
            Menu(0, "Mie Goreng", "Makanan", 15000,
                "Mie goreng lezat dengan sayuran dan bumbu spesial."),
            Menu(0, "Ayam Geprek", "Makanan", 18000,
                "Ayam crispy dengan sambal geprek pedas."),
            Menu(0, "Ayam Crispy", "Makanan", 17000,
                "Ayam goreng crispy dengan tekstur renyah."),
            Menu(0, "Ayam Bakar", "Makanan", 20000,
                "Ayam bakar dengan bumbu kecap khas warung."),
            Menu(0, "Soto Ayam", "Makanan", 16000,
                "Soto ayam hangat dengan kuah gurih."),
            Menu(0, "Bakso", "Makanan", 15000,
                "Bakso sapi dengan kuah hangat dan mie."),
            Menu(0, "Sop Ayam", "Makanan", 16000,
                "Sup ayam segar dengan sayuran pilihan."),
            Menu(0, "Rawon", "Makanan", 17000,
                "Rawon daging sapi dengan kuah kluwek."),
            Menu(0, "Rendang", "Makanan", 20000,
                "Rendang daging sapi dengan bumbu rempah."),
            Menu(0, "Gado-Gado", "Makanan", 15000,
                "Sayuran segar dengan saus kacang."),
            Menu(0, "Pecel", "Makanan", 14000,
                "Sayuran rebus dengan sambal kacang khas."),
            Menu(0, "Nasi Uduk", "Makanan", 15000,
                "Nasi gurih dengan lauk pelengkap."),
            Menu(0, "Nasi Padang", "Makanan", 20000,
                "Nasi dengan lauk khas masakan Padang."),
            Menu(0, "Mie Ayam", "Makanan", 15000,
                "Mie ayam dengan topping ayam gurih."),

            // 10 MENU MINUMAN
            Menu(0, "Es Teh Manis", "Minuman", 5000,
                "Es teh manis segar untuk menemani makan."),
            Menu(0, "Es Teh Tawar", "Minuman", 3000,
                "Es teh tawar dingin dan menyegarkan."),
            Menu(0, "Es Jeruk", "Minuman", 7000,
                "Minuman jeruk segar dengan es."),
            Menu(0, "Es Alpukat", "Minuman", 8000,
                "Jus alpukat lembut dan nikmat."),
            Menu(0, "Es Milo", "Minuman", 7000,
                "Minuman cokelat Milo dingin."),
            Menu(0, "Es Cappuccino", "Minuman", 8000,
                "Kopi cappuccino dingin dengan rasa creamy."),
            Menu(0, "Jus Mangga", "Minuman", 8000,
                "Jus mangga segar dan manis."),
            Menu(0, "Jus Strawberry", "Minuman", 8000,
                "Jus strawberry segar dan menyegarkan."),
            Menu(0, "Es Soda Gembira", "Minuman", 7000,
                "Minuman soda dengan susu dan sirup."),
            Menu(0, "Es Lemon Tea", "Minuman", 6000,
                "Perpaduan teh dan lemon yang menyegarkan.")
        )

        val namaTersimpan = database.ambilSemuaMenu()
            .map {
                it.nama.trim().lowercase(Locale.ROOT)
            }
            .toSet()

        for (menu in daftarMenuAwal) {
            if (menu.nama.trim().lowercase(Locale.ROOT) !in namaTersimpan) {
                database.tambahMenu(menu)
            }
        }
    }

    private fun muatMenuDariDatabase() {

        containerMenu.removeAllViews()

        // Hanya mengambil menu yang namanya ada di daftar 25 foto
        val semuaMenu = database.ambilSemuaMenu()

        val menuSesuaiFoto = semuaMenu.filter { menu ->
            namaMenuFoto.any { nama ->
                nama.equals(menu.nama.trim(), ignoreCase = true)
            }
        }

        val daftarTampil = when (kategoriAktif) {

            "Makanan" -> menuSesuaiFoto.filter {
                it.kategori.equals("Makanan", ignoreCase = true)
            }

            "Minuman" -> menuSesuaiFoto.filter {
                it.kategori.equals("Minuman", ignoreCase = true)
            }

            else -> menuSesuaiFoto
        }

        tampilkanMenu(daftarTampil)
    }

    private fun tampilkanMenu(daftarMenu: List<Menu>) {

        containerMenu.removeAllViews()

        if (daftarMenu.isEmpty()) {
            val pesan = TextView(this)
            pesan.text = "Belum ada menu tersedia."
            pesan.textSize = 14f
            pesan.setPadding(10, 20, 10, 20)
            containerMenu.addView(pesan)
            return
        }

        val inflater = LayoutInflater.from(this)

        for (menu in daftarMenu) {

            val itemView = inflater.inflate(
                R.layout.item_menu,
                containerMenu,
                false
            )

            val ivFotoMenu =
                itemView.findViewById<ImageView>(R.id.ivFotoMenu)

            val tvNamaMenu =
                itemView.findViewById<TextView>(R.id.tvNamaMenu)

            val tvKategori =
                itemView.findViewById<TextView>(R.id.tvKategori)

            val tvHarga =
                itemView.findViewById<TextView>(R.id.tvHarga)

            val btnDetail =
                itemView.findViewById<Button>(R.id.btnDetail)

            val btnTambahKeranjang =
                itemView.findViewById<Button>(R.id.btnTambahKeranjang)

            tvNamaMenu.text = menu.nama
            tvKategori.text = menu.kategori
            tvHarga.text = formatRupiah(menu.harga)

            // Menampilkan foto sesuai nama file drawable
            val namaGambar = menu.nama
                .lowercase(Locale.ROOT)
                .replace(" ", "_")
                .replace("-", "_")

            val gambarId = resources.getIdentifier(
                namaGambar,
                "drawable",
                packageName
            )

            if (gambarId != 0) {
                ivFotoMenu.setImageResource(gambarId)
            } else {
                ivFotoMenu.setImageResource(
                    android.R.drawable.ic_menu_gallery
                )
            }

            // Tombol detail
            btnDetail.setOnClickListener {

                val intent = Intent(
                    this,
                    DetailActivity::class.java
                )

                intent.putExtra("id", menu.id)
                intent.putExtra("nama", menu.nama)
                intent.putExtra("kategori", menu.kategori)
                intent.putExtra("harga", menu.harga)
                intent.putExtra("deskripsi", menu.deskripsi)

                startActivity(intent)
            }

            // Tombol tambah ke keranjang
            btnTambahKeranjang.visibility = View.VISIBLE
            btnTambahKeranjang.isEnabled = true

            btnTambahKeranjang.setOnClickListener {

                try {
                    val berhasil = database.tambahKeKeranjang(menu.id)

                    if (berhasil) {
                        Toast.makeText(
                            this,
                            "${menu.nama} berhasil ditambahkan!",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            this,
                            "Gagal menambahkan menu",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } catch (e: Exception) {
                    Toast.makeText(
                        this,
                        "Error: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

            containerMenu.addView(itemView)
        }
    }

    private fun formatRupiah(harga: Int): String {
        return "Rp" + String.format(
            Locale("id", "ID"),
            "%,d",
            harga
        ).replace(",", ".")
    }
}
