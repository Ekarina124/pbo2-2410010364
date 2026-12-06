# PBO 2 Pertemuan 11: Akses Database dengan JDBC

**Mata Kuliah:** Pemrograman Berbasis Objek 2 (TIF1508)
**Nama:** Siti Ekarina Septianor
**NPM:** 2410010364
**Kelas:** 5C REG BJM, Teknik Informatika, UNISKA Banjarmasin

Repository ini berisi proyek Maven `p11-jdbc-dasar` untuk Praktikum Pertemuan 11: koneksi JDBC ke MySQL (Laragon), CRUD dengan `PreparedStatement`, `try-with-resources`, dan konfigurasi koneksi terpusat.

---

## 1. Tautan Repository

Repository: **https://github.com/Ekarina124/pbo2-2410010364/tree/main/p11-jdbc-dasar**

Proyek berada di folder `p11-jdbc-dasar`, termasuk `CrudAnggotaKonsol`.

### Struktur proyek

```
pbo2-2410010364/
└── p11-jdbc-dasar/
    ├── database/
    │   └── pbo2_perpustakaan.sql
    ├── screenshots/
    │   ├── output-crud-anggota-1.png
    │   └── output-crud-anggota-2.png
    ├── src/main/java/id/ac/uniska/pbo2/p11/
    │   ├── KoneksiDatabase.java
    │   ├── UjiKoneksi.java
    │   ├── CrudBukuKonsol.java
    │   ├── DemoSqlInjection.java
    │   └── CrudAnggotaKonsol.java
    ├── config.example.properties
    ├── .gitignore
    └── pom.xml
```

### Cara menjalankan

1. Jalankan **Start All** di Laragon sampai MySQL aktif.
2. Buka HeidiSQL, muat `database/pbo2_perpustakaan.sql`, lalu jalankan dengan **F9**.
3. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan isinya dengan MySQL di komputer masing-masing:
   ```properties
   db.url=jdbc:mysql://localhost:3306/pbo2_perpustakaan
   db.user=root
   db.password=
   ```
4. Jalankan `UjiKoneksi` untuk memastikan koneksi berhasil.
5. Jalankan `CrudBukuKonsol`, `DemoSqlInjection`, dan `CrudAnggotaKonsol`.

> `config.properties` berisi kredensial asli dan **tidak di-commit** (tercantum di `.gitignore`).

---

## 2. Tangkapan Layar Keluaran CrudAnggotaKonsol

**Tangkapan layar 1**

![Keluaran CrudAnggotaKonsol 1](screenshots/output-crud-anggota-1.png)

**Tangkapan layar 2**

![Keluaran CrudAnggotaKonsol 2](screenshots/output-crud-anggota-2.png)

Keluaran menampilkan daftar anggota awal, anggota uji `2410099999` yang ditambahkan, dicari, diubah emailnya, dan dihapus kembali, serta percobaan menghapus anggota `2410010001` yang ditolak MySQL.

**Mengapa penghapusan anggota 2410010001 ditolak?**
Anggota tersebut masih memiliki riwayat di tabel `peminjaman`, yang mengacu ke tabel `anggota` lewat foreign key `fk_peminjaman_anggota`. MySQL menolak penghapusan supaya data peminjaman tidak menunjuk ke anggota yang sudah tidak ada (menjaga integritas referensial).

---

## 3. Jawaban Eksperimen Praktikum 6

**Eksperimen 1: Laragon di-Stop, lalu menjalankan `UjiKoneksi`**
Muncul pesan `Koneksi gagal: Communications link failure` dengan penyebab `Connection refused`. Aplikasi tidak dapat menjangkau server MySQL karena servernya mati.

**Eksperimen 2: `config.properties` diganti nama menjadi `config.txt`**
Terjadi `IllegalStateException` dengan pesan "File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties." Exception dilempar dari method `bacaKonfigurasi()`, yang dipanggil oleh `KoneksiDatabase.buka()`. `UjiKoneksi` hanya menangkap `SQLException`, sehingga program berhenti dengan stack trace.

**Eksperimen 3: Kode `PBO-101` diubah menjadi `PBO-001` di `CrudBukuKonsol`**
INSERT ditolak karena kode `PBO-001` sudah dipakai buku lain. Constraint yang bekerja adalah **UNIQUE** pada kolom `kode` (`Duplicate entry 'PBO-001' for key 'buku.kode'`).

**Eksperimen 4: Baris `ps.setString(1, "%" + kata + "%")` dihapus di `cariJudul`**
Terjadi `SQLException: No value specified for parameter 1` saat `executeQuery()`. Tanda `?` pada SQL membutuhkan nilai, sehingga tanpa `setString` query tidak dapat dijalankan.

---

## 4. Deklarasi Penggunaan AI

**Alat yang dipakai:** Claude (Anthropic).

**Keperluan:**

- Menganalisis pesan error koneksi (`The url cannot be null`) dan menemukan penyebabnya, yaitu file `config.properties` yang kosong.
- Memahami langkah menjalankan skrip SQL dan mengecek data di HeidiSQL.
- Membuat kerangka kode `CrudAnggotaKonsol`.
- Membantu menyusun draf jawaban eksperimen Praktikum 6 dan README ini.

Seluruh kode telah saya jalankan, uji, dan pahami sendiri. Hasil eksperimen dan tangkapan layar berasal dari komputer saya.
