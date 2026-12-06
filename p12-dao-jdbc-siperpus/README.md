# P10: Class Diagram dan Struktur Proyek MVC (SiPerpus)

Tugas individual (formatif) Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 10.

|               |                                        |
| ------------- | -------------------------------------- |
| Nama          | Siti Ekarina Septianor                 |
| NIM           | 2410010364                             |
| Kelas         | 5C REG BJM                             |
| Program Studi | Teknik Informatika, UNISKA Banjarmasin |
| Proyek        | `p10-mvc-siperpus`                     |

## Deskripsi Singkat

Aplikasi desktop Java Swing untuk mengelola data buku (tambah, ubah, hapus, cari) dengan pola **MVC** dan **DAO di memori**. Data disimpan di memori sehingga hilang saat aplikasi ditutup.

## Struktur Paket

```
id.ac.uniska.pbo2.siperpus
├── AplikasiBuku.java          # merakit model, view, dan controller
├── model
│   └── Buku.java
├── dao
│   └── BukuDao.java           # kontrak akses data
├── dao.memori
│   └── BukuDaoMemori.java     # penyimpanan di memori + data contoh
├── view
│   ├── PanelBuku.java (+ .form)
│   ├── DialogBuku.java (+ .form)
│   ├── JendelaBuku.java (+ .form)
│   └── BukuTableModel.java
└── controller
    └── BukuController.java
```

## Cara Menjalankan

1. Pastikan JDK 21 atau lebih baru dan Apache NetBeans sudah terpasang.
2. Clone repository ini, lalu buka proyek `p10-mvc-siperpus` di NetBeans.
3. Klik kanan proyek, pilih **Clean and Build** (agar `PanelBuku` terkompilasi).
4. Jalankan `AplikasiBuku.java` (klik kanan, **Run File**).

## Jawaban Eksperimen Praktikum 6

### Eksperimen 1: `BukuDaoMemori.denganContoh()` diganti `new BukuDaoMemori()`

**Yang tampil:** tabel kosong dan status di bawah menampilkan "Menampilkan 0 buku", karena DAO dibuat tanpa buku contoh.

**Kelas yang diubah:** hanya `AplikasiBuku` (satu baris). `BukuController`, `PanelBuku`, dan `BukuDao` tidak perlu diubah karena controller hanya mengenal interface `BukuDao`, bukan cara data diisi.

### Eksperimen 2: Menambah buku berkode `PBO-001`

Muncul pesan kesalahan "Kode PBO-001 sudah dipakai buku lain." Setelah pesan ditutup, dialog **Tambah Buku** terbuka lagi dengan isian sebelumnya (kode, judul, penulis, tahun, stok) sehingga tidak perlu mengetik ulang. Hal ini terjadi karena `BukuController.tambah()` memakai perulangan dan mengirim isian terakhir sebagai parameter `awal` saat memanggil `view.tampilkanDialog(...)`.

### Eksperimen 3: Memindahkan `dao.hapus` ke dalam `PanelBuku`

**Yang harus diimpor:** `PanelBuku` harus mengimpor `BukuDao` (dan memerlukan objek DAO, misalnya lewat konstruktor atau atribut), padahal sebelumnya tidak mengenal DAO sama sekali.

**Mengapa melanggar MVC:** aturan praktisnya, view tidak boleh memanggil DAO secara langsung. Jika `PanelBuku` memanggil `dao.hapus`, tampilan ikut mengurus data dan cara penyimpanannya. Akibatnya view menjadi terikat pada lapisan data, sulit diganti atau diuji, dan tanggung jawab controller (menghubungkan view dengan model) menjadi kacau.

### Eksperimen 4: Menambah `List<Buku> stokHabis();` pada `BukuDao`

**Yang langsung gagal dikompilasi:** `BukuDaoMemori`.

**Alasannya:** kelas ini `implements BukuDao`, sedangkan interface sekarang punya method abstrak baru yang belum diimplementasikan, sehingga muncul error bahwa kelas harus mengimplementasikan semua method abstrak. `BukuController` dan view tidak error karena hanya memakai tipe `BukuDao` dan belum memanggil method baru tersebut. Kelak `BukuDaoJdbc` (Pertemuan 12) juga harus menambahkan method ini.

### Eksperimen 5: Menambah tombol Cetak di Design `PanelBuku` tanpa event

**Kelas yang perlu diubah:** `BukuController`. Di sana listener tombol Cetak dipasang, dan aksi cetak ditulis sebagai method baru. `PanelBuku` hanya perlu tambahan getter (misalnya `getCetakButton()`) agar controller bisa mengambil tombolnya.

**Mengapa bukan `PanelBuku`:** view hanya bertugas menyusun komponen dan menampilkan data. Menanggapi aksi pengguna dan memanggil model adalah tanggung jawab controller, sama seperti tombol Tambah, Ubah, Hapus, dan Cari.

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas individual P10 ini saya menggunakan ChatGPT sebagai alat bantu untuk memahami materi, mencari penyebab kesalahan kode, dan memperbaiki penjelasan jawaban eksperimen.

Kode tetap saya jalankan dan periksa sendiri menggunakan NetBeans. Saya juga mempelajari kembali hasilnya agar memahami fungsi setiap bagian program.

---
