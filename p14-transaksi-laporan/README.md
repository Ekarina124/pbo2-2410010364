# P14: Transaksi, Laporan, dan Uji Kegunaan (SiPerpus)

Tugas individual (formatif) Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 14.

|               |                                        |
| ------------- | -------------------------------------- |
| Nama          | Siti Ekarina Septianor                 |
| NIM           | 2410010364                             |
| Kelas         | 5C REG BJM                             |
| Program Studi | Teknik Informatika, UNISKA Banjarmasin |
| Proyek        | `p14-transaksi-laporan`                |

## Deskripsi Singkat

Aplikasi desktop Java Swing **SiPerpus** dengan pola **MVC** dan **DAO dengan JDBC** ke database MySQL (`pbo2_perpustakaan`). Pada Pertemuan 14, seluruh halaman digabung dalam satu jendela bertab: **Buku**, **Anggota**, **Peminjaman** (pinjam dan kembali), serta **Laporan** (daftar peminjaman dan rekap per buku) yang dapat dicetak atau diekspor ke CSV.

## Struktur Paket

```
id.ac.uniska.pbo2.siperpus
├── AplikasiSiPerpus.java      # merakit DAO, service, view, dan controller
├── config                     # koneksi database
├── model                      # Buku, Anggota, Peminjaman, BarisLaporan, RekapBuku, StatusPeminjaman
├── dao                        # interface akses data dan DataAksesException
├── dao.jdbc                   # implementasi MySQL, termasuk LaporanDaoJdbc
├── dao.memori                 # penyimpanan di memori untuk pengujian
├── service                    # aturan peminjaman dan denda
├── util                       # Format, EksporCsv, Validator
├── view                       # JendelaUtama, panel, dialog (+ .form), table model, renderer
└── controller                 # Buku, Anggota, Peminjaman, dan Laporan
```

## Perubahan dari Pertemuan 12

| Bagian        | Perubahan                                                         |
| ------------- | ----------------------------------------------------------------- |
| Jendela utama | `JendelaUtama` bertab dengan menu File dan Bantuan                |
| Transaksi     | Halaman peminjaman dan pengembalian melalui `PeminjamanService`   |
| Laporan       | Daftar dengan `JOIN` dan penyaring, serta rekap dengan `GROUP BY` |
| Ekspor/cetak  | Ekspor CSV (`EksporCsv`) dan cetak tabel (`JTable.print`)         |

## Cara Menjalankan

1. Pastikan JDK 21 atau lebih baru, Apache NetBeans, dan Laragon (MySQL 8) sudah terpasang.
2. Aktifkan MySQL, lalu jalankan skrip `pbo2_perpustakaan.sql`.
3. Sesuaikan `config.properties` (`db.url`, `db.user`, `db.password`).
4. Buka proyek `p14-transaksi-laporan` di NetBeans, lalu **Clean and Build**.
5. Jalankan `AplikasiSiPerpus.java` (klik kanan, **Run File**).
6. Untuk pengujian, klik kanan proyek lalu pilih **Test**.

## Bukti Pengujian

![Test Results 39 test lulus](test-result.png)

## Jawaban Eksperimen Praktikum 6

### Eksperimen 1: Mengganti `IS NULL` menjadi `= NULL`

**Yang terlihat:** Tabel "Buku yang belum dikembalikan" menjadi kosong, padahal masih ada buku yang dipinjam.

**Alasannya:** Di SQL, perbandingan `= NULL` tidak pernah bernilai benar (selalu menghasilkan `UNKNOWN`), sehingga tidak ada baris yang lolos seleksi. Nilai kosong harus diperiksa menggunakan operator `IS NULL`. Setelah percobaan selesai, query dikembalikan menjadi `IS NULL`.

### Eksperimen 2: Meminjamkan buku kepada anggota yang sama sampai empat kali

**Pesan yang muncul:** `"Siti Ekarina Septianor sudah meminjam 3 buku. Kembalikan salah satu buku terlebih dahulu."`

**Kelas yang menghasilkan:** `PeminjamanService`. Aturan batas maksimal 3 buku diperiksa di dalam method `pinjam()` pada `PeminjamanService` dan dilempar sebagai `AturanPeminjamanException`. `PeminjamanController` menangkap pengecualian tersebut, lalu `PanelPeminjaman` menampilkannya sebagai dialog peringatan (`JOptionPane.WARNING_MESSAGE`).

### Eksperimen 3: Mengembalikan buku setelah jatuh tempo, lalu membuka tab Buku

**Yang terlihat:** Muncul dialog informasi beserta keterangan nominal denda keterlambatan (Rp1.000 per hari setelah jatuh tempo), dan ketika berpindah ke tab **Buku**, stok buku yang dikembalikan sudah otomatis bertambah 1.

**Alasannya:** `PeminjamanService` memperbarui kolom `tanggal_kembali` dan `denda` sekaligus menambah stok buku di database saat transaksi pengembalian berhasil. Ketika tab **Buku** dibuka, event `stateChanged` pada `halamanTab` menjalankan `bukuController::muatData`, sehingga data terbaru langsung dibaca ulang dari database tanpa perlu menekan tombol penyegar.

## Jawaban Eksperimen Tugas 2

### Eksperimen 1: Status Terlambat untuk 01/09/2026 sampai 30/09/2026

**Alasan hasilnya bisa berbeda di hari lain:** Status **Terlambat** ditentukan dengan membandingkan `jatuh_tempo` terhadap tanggal acuan (`LocalDate.now()` / hari ini) untuk peminjaman yang `tanggal_kembali`-nya masih `NULL`. Karena tanggal acuan berubah setiap hari, peminjaman yang hari ini belum melewati jatuh tempo akan otomatis masuk kategori **Terlambat** pada hari-hari berikutnya. Selain itu, buku yang sudah dikembalikan pada hari lain tidak akan muncul lagi pada penyaring status ini.

### Eksperimen 2: Membuka file CSV di Excel

**Yang terlihat:** Seluruh kolom terpisah rapi di Microsoft Excel, dan kolom **Denda** terbaca sebagai angka murni sehingga dapat langsung dijumlahkan menggunakan rumus `SUM`.

**Alasannya:** Nilai denda pada `BarisLaporanTableModel` dan `RekapBukuTableModel` disimpan dan dikembalikan sebagai tipe numerik (`Long`), sehingga `EksporCsv` menulis angka mentah (misalnya `3000`) ke file CSV, bukan teks berformat `"Rp3.000"`. Format mata uang Rupiah hanya diterapkan pada lapisan tampilan tabel melalui `RupiahRenderer`.

### Eksperimen 3: Cetak ke Microsoft Print to PDF

**Yang terlihat:** File PDF yang dihasilkan memuat judul `"SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026"` di bagian atas dan nomor halaman `"Halaman 1"` di bagian bawah halaman.

**Alasannya:** `LaporanController` menyusun teks judul berdasarkan jenis laporan aktif beserta rentang tanggal penyaringnya, lalu `PanelLaporan` mengirimkannya ke method `JTable.print(...)` menggunakan `MessageFormat` sebagai _header_ dan _footer_ pencetakan.

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas individual P14 ini saya menggunakan Claude dan Google Gemini sebagai alat bantu untuk membuat `PanelPeminjaman`, `PanelLaporan`, dan `JendelaUtama` beserta file `.form`, kelas pendukung tampilan, mendiagnosis kesalahan, serta menyusun draf README dan jawaban eksperimen.

Kode tetap saya jalankan dan periksa sendiri menggunakan NetBeans.
