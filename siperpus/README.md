# SiPerpus

SiPerpus (Sistem Informasi Perpustakaan) adalah aplikasi desktop untuk mencatat data buku, anggota,
peminjaman, dan laporan perpustakaan. Proyek mata kuliah Pemrograman Berbasis Objek 2, UNISKA Banjarmasin.

## Fitur
- Login petugas dengan kata sandi yang disimpan sebagai hash, dibatasi 3 kali percobaan.
- Tambah, ubah, hapus, dan cari data buku serta anggota.
- Peminjaman dengan pemeriksaan stok, batas 3 buku per anggota, jatuh tempo 7 hari.
- Pengembalian dengan denda Rp1.000 per hari keterlambatan.
- Laporan peminjaman per rentang tanggal dan status, rekap per buku, ekspor CSV, dan cetak.

## Prasyarat
| Perangkat | Versi |
|---|---|
| JDK | 25 |
| Apache NetBeans dengan Maven | Versi terbaru |
| MySQL | 8.0 (Laragon) |

## Instalasi
1. Clone repository ini, lalu buka foldernya di Apache NetBeans.
2. Jalankan MySQL, lalu jalankan skrip `database/pbo2_perpustakaan.sql` (misalnya lewat HeidiSQL).
3. Salin `config.example.properties` menjadi `config.properties`, lalu isi alamat, user, dan kata sandi MySQL.
4. Jalankan Run Project (F6), lalu masuk dengan akun contoh.

| Username | Kata sandi |
|---|---|
| admin | admin123 |
| petugas | petugas123 |

Akun contoh hanya untuk latihan.

## Membuat File JAR
1. Klik kanan proyek, pilih Clean and Build.
2. Letakkan `target/siperpus.jar` dan `config.properties` di folder yang sama.
3. Dari folder tersebut jalankan `java -jar siperpus.jar`.

## Struktur Paket
| Paket | Tanggung jawab |
|---|---|
| `model` | Data aplikasi |
| `dao`, `dao.jdbc`, `dao.memori` | Interface akses data, implementasi MySQL, dan memori untuk test |
| `service` | Aturan peminjaman dan autentikasi |
| `controller` | Menghubungkan view dengan service atau DAO |
| `view` | Form Swing (`.java` dan `.form`) |
| `util` | Validasi, format, ekspor CSV |
| `config` | Koneksi database |

## Pengujian
Klik kanan proyek lalu pilih Test, atau `mvn test`. Test tidak memerlukan database.

## Alur Kerja Git Tim
Satu branch per fitur, buka pull request ke `main`, minimal satu anggota lain mereview sebelum merge.
Jangan commit `config.properties` atau folder `target`.

## Tim dan Deklarasi AI
| Nama | NPM | Kontribusi utama |
|---|---|---|
| (isi) | (isi) | (isi) |

AI yang dipakai: Claude, untuk membantu menyiapkan kelas login, DialogLogin, test autentikasi,
konfigurasi build, skrip tabel pengguna, README, dan template pull request.
Cara tim memeriksa hasilnya: (isi).
