# 🍽️ WARUNG RASA
### Aplikasi Katalog Menu Makanan dan Minuman Berbasis Android

## 1. Identitas Mahasiswa

| Keterangan | Informasi |
|---|---|
| Nama | Widhiya Aprilia |
| NIM | 2305101025 |
| Kelas | 7B |
| Program Studi | Teknik Informatika |
| Mata Kuliah | Pemrograman Mobile |
| Tahun Akademik | 2026/2027 |

## 2. Deskripsi Aplikasi

**WARUNG RASA** merupakan aplikasi katalog menu makanan dan minuman berbasis Android yang dibuat untuk membantu pengguna melihat daftar menu, mengetahui informasi harga dan deskripsi makanan, serta melakukan pengelolaan pesanan melalui keranjang.

Aplikasi ini dikembangkan menggunakan bahasa pemrograman Kotlin dengan tampilan Android XML dan penyimpanan data menggunakan SQLite.

WARUNG RASA mengusung desain *Warm Restaurant* dengan perpaduan warna hangat sehingga memberikan tampilan sederhana, nyaman, dan menarik bagi pengguna.

## 3. Latar Belakang

Perkembangan teknologi mobile memberikan kemudahan dalam penyampaian informasi, termasuk informasi menu makanan dan minuman.

Pencatatan menu secara manual dapat menyulitkan proses pengelolaan data. Oleh karena itu, dibuat aplikasi WARUNG RASA sebagai media katalog digital yang dapat menampilkan informasi menu dan membantu pengguna mengelola pesanan.

## 4. Tujuan Aplikasi

Tujuan pembuatan aplikasi WARUNG RASA adalah:

1. Membuat aplikasi katalog makanan dan minuman berbasis Android.
2. Mempermudah pengguna melihat daftar menu berdasarkan kategori.
3. Menampilkan informasi detail menu dan harga.
4. Menyediakan fitur penambahan menu baru.
5. Mengelola pesanan melalui fitur keranjang.
6. Menerapkan penyimpanan data menggunakan SQLite.

## 5. Teknologi yang Digunakan

| Teknologi | Kegunaan |
|---|---|
| Kotlin | Bahasa pemrograman aplikasi |
| Android Studio | IDE pengembangan aplikasi |
| XML | Membuat tampilan antarmuka |
| SQLite | Menyimpan data menu dan keranjang |
| SQLiteOpenHelper | Membantu pengelolaan database |
| GitHub | Menyimpan dan mengelola source code |

## 6. Fitur Aplikasi

- **Katalog Menu:** Menampilkan daftar makanan dan minuman.
- **Kategori Menu:** Memisahkan menu berdasarkan kategori makanan dan minuman.
- **Detail Menu:** Menampilkan nama, kategori, harga, dan deskripsi menu.
- **Tambah Menu:** Memungkinkan pengguna menambahkan menu baru.
- **Keranjang:** Menambahkan menu ke daftar pesanan.
- **Pengaturan Jumlah:** Mengubah jumlah pesanan dalam keranjang.
- **Hapus Pesanan:** Menghapus menu dari keranjang.
- **Total Harga:** Menghitung total harga seluruh pesanan.
- **Database SQLite:** Menyimpan data menu dan keranjang secara lokal.

## 7. Struktur Database

Aplikasi WARUNG RASA menggunakan database SQLite dengan nama `WarungRasa.db`.

### Tabel `menu`

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| id | INTEGER | Primary Key |
| nama | TEXT | Nama menu |
| kategori | TEXT | Kategori makanan atau minuman |
| harga | INTEGER | Harga menu |
| deskripsi | TEXT | Deskripsi menu |

### Tabel `keranjang`

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| id | INTEGER | Primary Key |
| menu_id | INTEGER | ID menu yang dipesan |
| jumlah | INTEGER | Jumlah pesanan |

## 8. Struktur Repository

Berikut gambaran struktur repository proyek WARUNG RASA. Nama folder dan file perlu disesuaikan dengan susunan yang benar-benar terdapat di repository GitHub.

```text
2305101025-7B-BukuMenuMakanan-Final/
│
├── README.md
│
├── mobile/
│   └── BukuMenuMakanan/
│       ├── app/
│       │   └── src/
│       │       └── main/
│       │           ├── java/
│       │           │   └── com/example/bukumenumakanan/
│       │           │       ├── MainActivity.kt
│       │           │       ├── DetailActivity.kt
│       │           │       ├── FormMenuActivity.kt
│       │           │       ├── KeranjangActivity.kt
│       │           │       ├── DatabaseHelper.kt
│       │           │       ├── Menu.kt
│       │           │       └── ItemKeranjang.kt
│       │           │
│       │           ├── res/
│       │           │   ├── drawable/
│       │           │   ├── layout/
│       │           │   ├── mipmap/
│       │           │   └── values/
│       │           │
│       │           └── AndroidManifest.xml
│       │
│       ├── build.gradle.kts
│       └── ...
│
├── database/
│   └── WarungRasa.db
│
└── screenshots/
```

## 9. Cara Menjalankan Aplikasi

1. Pastikan Android Studio sudah terpasang.
2. Clone atau download repository WARUNG RASA dari GitHub.
3. Buka Android Studio.
4. Pilih **Open** dan arahkan ke folder proyek Android yang berisi file Gradle.
5. Tunggu proses Gradle Sync sampai selesai.
6. Hubungkan perangkat Android atau jalankan emulator.
7. Klik tombol **Run** untuk menjalankan aplikasi.

## 10. Database

Aplikasi menggunakan SQLite sebagai database lokal.

Database digunakan untuk menyimpan:
- Data menu makanan dan minuman.
- Kategori menu.
- Harga dan deskripsi menu.
- Data pesanan dalam keranjang.

Pengelolaan database dilakukan menggunakan class `DatabaseHelper` yang menggunakan `SQLiteOpenHelper`.

## 11. Tampilan Aplikasi

Screenshot aplikasi dapat ditambahkan pada folder `screenshots/`.

Contoh tampilan yang dapat disertakan:

- Halaman utama katalog menu.
- Halaman detail menu.
- Halaman tambah menu.
- Halaman keranjang.
- Tampilan aplikasi saat dijalankan pada perangkat Android.

<!-- Setelah screenshot diunggah, tambahkan gambar menggunakan format:
![Halaman Utama](screenshots/halaman-utama.png)
-->

## 12. Pengembang

**Widhiya Aprilia**  
NIM: 2305101025  
Kelas: 7B

Proyek ini dibuat untuk memenuhi tugas Ujian Tengah Semester (UTS) mata kuliah Pemrograman Mobile.
