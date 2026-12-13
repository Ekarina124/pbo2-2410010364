# P12: Integrasi GUI dan Database dengan DAO (SiPerpus)

Tugas individual (formatif) Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 12.

|               |                                        |
| ------------- | -------------------------------------- |
| Nama          | Siti Ekarina Septianor                 |
| NIM           | 2410010364                             |
| Kelas         | 5C REG BJM                             |
| Program Studi | Teknik Informatika, UNISKA Banjarmasin |
| Proyek        | `p12-dao-jdbc-siperpus`                |

## Deskripsi Singkat

Aplikasi desktop Java Swing untuk mengelola data buku (tampil, cari, tambah, ubah, hapus) dengan pola **MVC** dan **DAO dengan JDBC**. Pada Pertemuan 10 data disimpan di memori (`BukuDaoMemori`) sehingga hilang saat aplikasi ditutup. Pada Pertemuan 12 penyimpanan diganti ke database **MySQL** (`pbo2_perpustakaan`) melalui `BukuDaoJdbc`, tanpa mengubah view dan controller.

## Struktur Paket

```
id.ac.uniska.pbo2.siperpus
├── AplikasiBuku.java          # merakit DAO, view, dan controller (memakai BukuDaoJdbc)
├── config
│   └── Database.java         # satu-satunya tempat membuka koneksi (baca config.properties)
├── model
│   └── Buku.java
├── dao
│   ├── BukuDao.java           # kontrak akses data
│   └── DataAksesException.java # pembungkus SQLException (unchecked)
├── dao.jdbc
│   └── BukuDaoJdbc.java       # seluruh SQL tabel buku (PreparedStatement)
├── dao.memori
│   └── BukuDaoMemori.java     # penyimpanan di memori (dari P10, untuk pengujian)
├── view
│   ├── PanelBuku.java (+ .form)
│   ├── DialogBuku.java (+ .form)
│   ├── JendelaBuku.java (+ .form)
│   └── BukuTableModel.java
└── controller
    └── BukuController.java    # setiap aksi dibungkus jalankan()
```

## Perubahan dari Pertemuan 10

| File                                      | Perubahan                                                                                         |
| ----------------------------------------- | ------------------------------------------------------------------------------------------------- |
| `config/Database.java`                    | Baru                                                                                              |
| `dao/DataAksesException.java`             | Baru                                                                                              |
| `dao/jdbc/BukuDaoJdbc.java`               | Baru                                                                                              |
| `controller/BukuController.java`          | Setiap aksi dibungkus `jalankan()`                                                                |
| `AplikasiBuku.java`                       | `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoJdbc()`, judul jendela diberi keterangan MySQL |
| `Buku`, `BukuDao`, view, `BukuTableModel` | Tidak berubah                                                                                     |

## Cara Menjalankan

1. Pastikan JDK, Apache NetBeans, dan Laragon (MySQL) sudah terpasang.
2. Aktifkan MySQL di Laragon, lalu pastikan database `pbo2_perpustakaan` sudah dibuat (skrip ada di folder `database`).
3. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan `db.url`, `db.user`, dan `db.password` bila perlu. File `config.properties` tidak ikut di-commit (ada di `.gitignore`).
4. Clone repository ini, lalu buka proyek `p12-dao-jdbc-siperpus` di NetBeans.
5. Klik kanan proyek, pilih **Clean and Build**.
6. Jalankan `AplikasiBuku.java` (klik kanan, **Run File**).

## Jawaban Eksperimen Praktikum 6

### Eksperimen 1: Menambah satu buku, menutup aplikasi, lalu menjalankannya lagi

**Yang terlihat:** buku yang baru ditambahkan masih ada di tabel setelah aplikasi dijalankan ulang.

**Perbandingan dengan Pertemuan 10:** pada Pertemuan 10 data disimpan di `List` dalam memori, jadi hilang saat aplikasi ditutup dan tabel kembali berisi buku contoh. Pada Pertemuan 12 data disimpan di tabel `buku` pada MySQL, sehingga tetap ada walaupun aplikasi ditutup.

### Eksperimen 2: Menghapus buku PBO-001

**Yang terlihat:** penghapusan ditolak dan muncul pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." disertai detail penyebab dari MySQL.

**Mengapa ditolak:** buku `PBO-001` sudah dipakai di tabel peminjaman. Kolom `id_buku` pada tabel peminjaman memiliki _foreign key_ ke tabel `buku`, sehingga MySQL menolak `DELETE` agar tidak ada riwayat peminjaman yang kehilangan bukunya.

**Asal pesan:** MySQL melempar `SQLIntegrityConstraintViolationException`. Exception ini ditangkap di `BukuDaoJdbc.hapus()` lalu dibungkus menjadi `DataAksesException` dengan pesan yang ramah. Pesan itu diteruskan sampai `jalankan()` di `BukuController`, yang menampilkannya lewat `view.tampilkanKesalahan(...)`, ditambah baris "Detail" dari penyebab aslinya.

### Eksperimen 3: Menghentikan MySQL (Stop di Laragon), lalu klik Cari

**Yang terlihat:** aplikasi tidak berhenti, tetapi muncul dialog kesalahan "Data buku gagal dibaca." dengan baris "Detail" berisi pesan _Communications link failure_ dari JDBC. Setelah MySQL dijalankan kembali, tombol Cari berfungsi normal.

**Alasannya:** `Database.buka()` melempar `SQLException` karena tidak bisa tersambung ke server. `BukuDaoJdbc.query()` membungkusnya menjadi `DataAksesException("Data buku gagal dibaca.", e)`, lalu `jalankan()` di controller menangkapnya dan menampilkan pesan kepada pengguna, sehingga aplikasi tetap berjalan.

### Eksperimen 4: `UPDATE` lewat HeidiSQL, lalu klik Cari

**Perintah:** `UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001'`

**Yang terlihat:** setelah klik Cari, judul buku `GIT-001` di tabel langsung berubah menjadi "Pro Git Edisi 2".

**Alasannya:** aplikasi tidak menyimpan salinan data di memori. Setiap kali Cari ditekan, controller memanggil DAO, dan DAO menjalankan `SELECT` baru ke MySQL sehingga data yang tampil selalu yang terbaru di database, termasuk perubahan dari luar aplikasi. Perubahan di HeidiSQL dan aplikasi memakai sumber data yang sama.

### Eksperimen 5: Mengganti kembali menjadi `BukuDaoMemori.denganContoh()`

**Yang terlihat:** aplikasi tetap berjalan walaupun MySQL mati. Tabel hanya berisi buku contoh dari memori, dan perubahan data hilang setelah aplikasi ditutup.

**Alasannya:** `BukuDaoMemori` tidak memakai `Database` maupun JDBC sama sekali, sehingga tidak bergantung pada MySQL. Ini membuktikan view dan controller hanya mengenal interface `BukuDao`, jadi penyimpanan dapat diganti hanya dengan mengubah satu baris di `AplikasiBuku`. Setelah percobaan, baris tersebut dikembalikan menjadi `new BukuDaoJdbc()`.

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas individual P12 ini saya menggunakan ChatGPT sebagai alat bantu untuk memahami materi, mencari penyebab kesalahan kode, dan memperbaiki penjelasan jawaban eksperimen.

Kode tetap saya jalankan dan periksa sendiri menggunakan NetBeans. Saya juga mempelajari kembali hasilnya agar memahami fungsi setiap bagian program.

---
