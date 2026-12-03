# ☕ CoffeeKu – Sistem Manajemen Coffee Shop

## 1. Identitas Kelompok

| Keterangan | Informasi |
|---|---|
| Nama Proyek | CoffeeKu |
| Tema | Coffee Shop & Modern Cafe |
| Mata Kuliah | Pemrograman Berorientasi Objek (PBO) |
| Program Studi | Sistem Informasi |
| Fakultas | Ilmu Komputer |
| Universitas | Universitas Singaperbangsa Karawang |

### Anggota Kelompok

| No. | Nama | NIM |
|---|---|---|
| 1 | Florencia Irena Nifili Gulo | 2510631250033 |
| 2 | Imelvi Karnia Zalukhu | 2510631250018 |
| 3 | Nadia Herawati | 2510631250015 |

---

## 2. Deskripsi Proyek

CoffeeKu merupakan aplikasi manajemen coffee shop berbasis desktop yang dikembangkan menggunakan bahasa pemrograman Java dengan menerapkan konsep Pemrograman Berorientasi Objek (PBO).

Aplikasi ini dirancang untuk membantu pengelolaan operasional coffee shop, mulai dari pengelolaan data menu, pengaturan stok, proses transaksi penjualan, pembayaran, hingga pencatatan riwayat transaksi.

CoffeeKu menggunakan Java Swing sebagai teknologi antarmuka pengguna, JDBC sebagai penghubung aplikasi dengan database, serta MySQL sebagai sistem pengelolaan basis data.

## 3. Fitur Aplikasi

- **Dashboard:** Menampilkan ringkasan informasi jumlah menu, transaksi, pendapatan, dan stok.
- **Kelola Menu:** Menambahkan, menampilkan, mengubah, menghapus, dan mencari data menu.
- **Pengelolaan Stok:** Mengelola dan memperbarui jumlah stok menu.
- **Transaksi:** Memproses pesanan, menghitung total pembayaran, dan kembalian.
- **Riwayat Transaksi:** Menampilkan data transaksi yang telah tersimpan.

## 4. Penerapan Konsep Pemrograman Berorientasi Objek

Aplikasi CoffeeKu menerapkan empat prinsip utama Pemrograman Berorientasi Objek (PBO):

1. **Encapsulation:** Menerapkan pembatasan akses atribut menggunakan modifier private serta menyediakan method getter dan setter.
2. **Inheritance:** Kelas Makanan dan Minuman mewarisi atribut serta method dari kelas MenuItem.
3. **Abstraction:** Menggunakan kelas abstrak MenuItem dan method abstrak untuk mendefinisikan karakteristik umum objek menu.
4. **Polymorphism:** Menerapkan overriding method pada kelas Makanan dan Minuman sehingga method yang diwariskan dapat memiliki implementasi berbeda.

## 5. Teknologi yang Digunakan

| Komponen | Teknologi |
|---|---|
| Bahasa Pemrograman | Java |
| Antarmuka Pengguna | Java Swing |
| Database | MySQL |
| Database Connectivity | JDBC |
| Database Server | XAMPP |
| IDE | Visual Studio Code |
| Java Development Kit | JDK |

## 6. Persyaratan Sistem

Untuk menjalankan aplikasi CoffeeKu, diperlukan:

- Sistem operasi Windows atau sistem operasi lain yang mendukung Java.
- Java Development Kit (JDK).
- XAMPP atau MySQL Server.
- Visual Studio Code atau IDE Java lainnya.
- MySQL Connector/J.

## 7. Struktur Folder Proyek

```text
CoffeeKu/
│
├── src/
│   └── coffeeku/
│       ├── Main.java
│       ├── Dashboard.java
│       ├── MenuItem.java
│       ├── Makanan.java
│       ├── Minuman.java
│       ├── DetailPesanan.java
│       ├── MenuManager.java
│       ├── MenuDAO.java
│       ├── TransaksiDAO.java
│       ├── Koneksi.java
│       └── images/
│
├── database/
│   └── coffeeku_db.sql
│
├── docs/
│   ├── Laporan_UAS_CoffeeKu.pdf
│   └── Class_Diagram.png
│
├── lib/
│   └── mysql-connector-j.jar
│
├── release/
│   └── CoffeeKu.jar
│
└── README.md
```

*Catatan: Struktur folder dan nama file disesuaikan dengan isi repository final.*

## 8. Cara Instalasi dan Menjalankan Aplikasi

### A. Persiapan Database

1. Instal dan jalankan XAMPP.
2. Aktifkan Apache dan MySQL.
3. Buka phpMyAdmin melalui browser.
4. Buat database dengan nama `coffeeku_db`.
5. Import file `coffeeku_db.sql` dari folder `database`.
6. Pastikan database berhasil dibuat dan tabel telah tersedia.

### B. Menjalankan Aplikasi melalui Source Code

1. Clone atau unduh repository CoffeeKu dari GitHub.
2. Buka folder proyek menggunakan Visual Studio Code.
3. Pastikan JDK dan MySQL Connector/J telah dikonfigurasi.
4. Periksa konfigurasi koneksi database pada file `Koneksi.java`.
5. Pastikan MySQL aktif dan database `coffeeku_db` tersedia.
6. Jalankan aplikasi melalui kelas `Dashboard.java`.

## 9. Database

Aplikasi CoffeeKu menggunakan MySQL dengan nama database `coffeeku_db`.

Database digunakan untuk menyimpan dan mengelola data menu, stok, transaksi, serta detail transaksi. File SQL yang berisi struktur database dan data awal disediakan dalam folder `database`.

## 10. Dokumentasi Proyek

Dokumentasi proyek CoffeeKu meliputi:

- Laporan akhir Ujian Akhir Semester.
- Class Diagram aplikasi.
- Source code program.
- File database dan data awal.

Dokumen pendukung dapat ditemukan pada folder `docs`, sedangkan source code dan database tersedia pada folder masing-masing.

## 11. Tujuan Pengembangan

Proyek CoffeeKu dikembangkan sebagai bentuk penerapan konsep Pemrograman Berorientasi Objek dalam membangun aplikasi desktop yang dapat membantu proses pengelolaan coffee shop secara terstruktur, efektif, dan terintegrasi dengan database.

---

**Dikembangkan oleh Kelompok CoffeeKu**  
Program Studi Sistem Informasi  
Fakultas Ilmu Komputer  
Universitas Singaperbangsa Karawang  
**2026**
