# P13 - Exception Handling dan Unit Test

Proyek `p13-exception-junit` untuk mata kuliah Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 13.

- **Nama:** (isi nama Anda)
- **NPM:** 2410010364
- **Program Studi:** Teknik Informatika, UNISKA Banjarmasin

## Isi Proyek

| Bagian                      | Keterangan                                                                                  |
| --------------------------- | ------------------------------------------------------------------------------------------- |
| `AturanPeminjamanException` | Custom exception _checked_ untuk pelanggaran aturan perpustakaan                            |
| `PeminjamanService`         | Aturan bisnis `pinjam`, `kembalikan`, `hitungDenda`, dan **`perpanjang`** (latihan mandiri) |
| `Validator`                 | Validasi format isian (NPM, email, kode buku, tahun terbit)                                 |
| `ValidatorTest`             | 17 test                                                                                     |
| `PeminjamanServiceTest`     | 12 test                                                                                     |
| `PerpanjanganTest`          | 4 test (file test tidak diubah)                                                             |

### Aturan method `perpanjang`

- Menambah jatuh tempo 7 hari.
- Hanya boleh satu kali per peminjaman.
- Ditolak jika peminjaman sudah terlambat atau sudah dikembalikan.
- Setiap pelanggaran melempar `AturanPeminjamanException` dengan pesan yang jelas.

---

## 1. Hasil Test: 33 Test Lulus

Hasil menjalankan Test pada seluruh proyek (klik kanan proyek, lalu Test), tanpa mengubah file test:

```
Tests run: 12, Failures: 0, Errors: 0 -- in ...service.PeminjamanServiceTest
Tests run: 4,  Failures: 0, Errors: 0 -- in ...service.PerpanjanganTest
Tests run: 17, Failures: 0, Errors: 0 -- in ...util.ValidatorTest
Tests run: 33, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

**Tangkapan layar panel Test Results:**

![Panel Test Results menunjukkan 33 test lulus](screenshot/1.png)

![Output Maven menunjukkan 33 test lulus dan BUILD SUCCESS](screenshot/2.png)

---

## 2. Catatan Hasil Eksperimen Praktikum 6

Setiap eksperimen dikerjakan satu per satu pada seluruh proyek: kode diubah, Test dijalankan, hasilnya dicatat, lalu kode dikembalikan seperti semula. Seluruh hasil di bawah diambil dari output Maven di komputer saya. Setelah semua eksperimen selesai, kode sudah dikembalikan dan 33 test lulus kembali.

### Eksperimen 1: `DENDA_PER_HARI` diubah menjadi 2000

**Perubahan:** `public static final long DENDA_PER_HARI = 2000;`

**Hasil:** `Tests run: 33, Failures: 3, Errors: 0`

| Test yang gagal                                                | Pesan kegagalan                     |
| -------------------------------------------------------------- | ----------------------------------- |
| `kembaliTerlambatDikenaiDenda` (baris 97)                      | `expected: <3000> but was: <6000>`  |
| `hitungDendaSesuaiHariTerlambat` baris data 1 hari (baris 124) | `expected: <1000> but was: <2000>`  |
| `hitungDendaSesuaiHariTerlambat` baris data 5 hari (baris 124) | `expected: <5000> but was: <10000>` |

**Penjelasan:** Test menulis nilai denda harapan secara langsung (3000, 1000, 5000), yaitu tarif Rp1.000 per hari. Setelah tarif menjadi Rp2.000, hasil perhitungan menjadi dua kali lipat sehingga tidak sama dengan harapan. Dua baris parameterized dengan selisih `-2` dan `0` tetap lulus karena dendanya 0 berapa pun tarifnya. Kegagalan ini menunjukkan test menjaga aturan bisnis: tarif denda tidak dapat berubah tanpa disadari.

---

### Eksperimen 2: `Math.max(0, ...)` dihapus dari `hitungDenda`

**Perubahan:** `return hariTerlambat * DENDA_PER_HARI;`

**Hasil:** `Tests run: 33, Failures: 1, Errors: 0`

| Test yang gagal                                                 | Pesan kegagalan                  |
| --------------------------------------------------------------- | -------------------------------- |
| `hitungDendaSesuaiHariTerlambat` baris data -2 hari (baris 124) | `expected: <0> but was: <-2000>` |

**Penjelasan:** Jika buku dikembalikan sebelum jatuh tempo (selisih `-2` hari), `ChronoUnit.DAYS.between` menghasilkan angka negatif. Tanpa `Math.max(0, ...)`, denda ikut menjadi negatif (-Rp2.000), padahal seharusnya Rp0. Artinya perpustakaan "membayar" anggota yang mengembalikan lebih cepat. Ini kasus batas (_edge case_) yang hanya terdeteksi karena ada data uji `-2`.

Dampaknya juga terlihat di log `PerpanjanganTest`: muncul baris `INFO: Peminjaman 1 selesai, denda -3000`. Test tersebut tetap lulus karena hanya memeriksa penolakan perpanjangan, tetapi bug ini sudah mencemari data denda.

---

### Eksperimen 3: pemeriksaan `sudahKembali()` pada `kembalikan` dijadikan komentar

**Perubahan:**

```java
// if (peminjaman.sudahKembali()) {
//     throw new AturanPeminjamanException("Buku pada peminjaman ini sudah dikembalikan.");
// }
```

**Hasil:** `Tests run: 33, Failures: 1, Errors: 0`

| Test yang gagal                                                          | Pesan kegagalan                                                               |
| ------------------------------------------------------------------------ | ----------------------------------------------------------------------------- |
| `kembalikanDuaKaliDitolak` ("Mengembalikan dua kali ditolak"), baris 106 | `Expected ...AturanPeminjamanException to be thrown, but nothing was thrown.` |

**Penjelasan:** Tanpa pemeriksaan tersebut, pengembalian kedua diproses seperti biasa dan tidak melempar exception, padahal test mengharapkan penolakan. Log juga menunjukkan dua baris `Peminjaman 1 selesai, denda 0` berturut-turut pada test yang sama, tanda bahwa pengembalian kedua benar-benar dijalankan. Dampak nyatanya, stok buku bertambah lagi pada setiap pengembalian ulang sehingga stok di sistem melebihi jumlah buku yang sebenarnya. Test `perpanjanganDitolakJikaSudahKembali` tetap lulus karena `perpanjang` memiliki pemeriksaan `sudahKembali()` sendiri.

---

### Eksperimen 4: anotasi `@BeforeEach` dihapus dari `PeminjamanServiceTest`

**Perubahan:** baris `@BeforeEach` di atas method `siapkanData()` dihapus.

**Hasil:** `Tests run: 33, Failures: 1, Errors: 7`. Semuanya terjadi pada `PeminjamanServiceTest` (`Tests run: 12, Failures: 1, Errors: 7`). `PerpanjanganTest` dan `ValidatorTest` tetap lulus.

| Test yang gagal                                          | Jenis   | Pesan                                                                                                               |
| -------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------- |
| `pinjamMengurangiStokDanMenetapkanJatuhTempo` (baris 49) | Error   | `NullPointerException ... because "this.anggota" is null`                                                           |
| `pinjamDitolakJikaStokHabis` (baris 58)                  | Error   | `NullPointerException ... because "this.buku" is null`                                                              |
| `pinjamDitolakJikaMencapaiBatas` (baris 67)              | Error   | `NullPointerException ... because "this.bukuDao" is null`                                                           |
| `pinjamDitolakJikaAnggotaTidakAda` (baris 78)            | Failure | `Unexpected exception type thrown, expected: <AturanPeminjamanException> but was: <java.lang.NullPointerException>` |
| `kembaliTepatWaktu` (baris 85)                           | Error   | `NullPointerException ... because "this.anggota" is null`                                                           |
| `kembaliTerlambatDikenaiDenda` (baris 95)                | Error   | `NullPointerException ... because "this.anggota" is null`                                                           |
| `kembalikanDuaKaliDitolak` (baris 104)                   | Error   | `NullPointerException ... because "this.anggota" is null`                                                           |
| `tanggalKembaliSebelumPinjamDitolak` (baris 114)         | Error   | `NullPointerException ... because "this.anggota" is null`                                                           |

**Penjelasan:** `siapkanData()` tidak lagi dijalankan otomatis, sehingga field `service`, `bukuDao`, `buku`, dan `anggota` tetap `null`. Setiap test yang memakainya langsung terkena `NullPointerException`, itulah sebabnya hampir semua pesannya menyebut `"this.anggota" is null`, `"this.buku" is null`, atau `"this.bukuDao" is null`. Satu test berstatus Failure, bukan Error, karena `assertThrows` mengharapkan `AturanPeminjamanException` tetapi yang muncul `NullPointerException`. Test `hitungDendaSesuaiHariTerlambat` tetap lulus karena memakai method `static` dan tidak membutuhkan data awal. Eksperimen ini membuktikan fungsi `@BeforeEach`: menyiapkan data yang sama sebelum setiap test sehingga test tidak saling bergantung.

-->

---

### Ringkasan Eksperimen

| No  | Perubahan                        | Hasil               | Yang dibuktikan                                   |
| --- | -------------------------------- | ------------------- | ------------------------------------------------- |
| 1   | `DENDA_PER_HARI` = 2000          | 3 Failure           | Test menjaga tarif denda                          |
| 2   | `Math.max` dihapus               | 1 Failure           | Denda tidak boleh negatif                         |
| 3   | Cek `sudahKembali()` dikomentari | 1 Failure           | Satu peminjaman tidak boleh dikembalikan dua kali |
| 4   | `@BeforeEach` dihapus            | 1 Failure + 7 Error | Data awal harus disiapkan sebelum setiap test     |

---

## 3. Jawaban Pertanyaan Refleksi

**1. Mengapa `AturanPeminjamanException` checked, sedangkan `DataAksesException` unchecked?**

Stok habis, batas pinjam tercapai, atau buku sudah dikembalikan adalah kondisi wajar dalam operasional perpustakaan. Pemanggil dapat dan harus memikirkannya, misalnya dengan memberi tahu pengguna. Karena itu dibuat _checked_ agar kompiler memaksa pemanggil menangani atau meneruskannya dengan `throws`. Sebaliknya, kegagalan akses database (koneksi putus, query error) bersifat teknis dan jarang bisa diperbaiki di setiap tempat pemanggilan. Jika dibuat _checked_, setiap method di semua lapisan harus menambah `throws` atau `try-catch` yang sebenarnya tidak bisa berbuat apa-apa. Maka `DataAksesException` dibuat _unchecked_ dan cukup ditangani sekali di tempat yang tepat.

**2. Apa perbedaan pesan untuk pengguna dan catatan log untuk programmer?**

Pesan untuk pengguna ditulis dalam bahasa yang mudah dipahami dan memberi tahu apa yang bisa dilakukan, misalnya `Stok buku "Core Java" sedang habis.` Pesan ini tidak memuat istilah teknis. Catatan log ditujukan bagi programmer untuk melacak kejadian dan mencari penyebab masalah: waktu, nama kelas, method, level (INFO, WARNING, SEVERE), dan detail teknis seperti ID transaksi atau _stack trace_. Detail teknis tidak ditampilkan ke pengguna karena membingungkan dan dapat membocorkan struktur internal aplikasi.

**3. Mengapa unit test service tidak memakai MySQL?**

- **Cepat:** DAO di memori membuat 33 test selesai dalam hitungan detik tanpa menunggu koneksi database.
- **Mandiri:** test tidak bergantung pada server MySQL yang harus menyala, ataupun pada isi tabel yang bisa berubah.
- **Konsisten:** setiap test mulai dari data yang sama sehingga hasilnya dapat diulang.
- **Fokus:** yang diuji adalah aturan bisnis di service, bukan koneksi atau query SQL. Hal ini dimungkinkan karena service hanya bergantung pada _interface_ DAO, sehingga implementasi aslinya dapat diganti `DaoMemori`.

**4. Test mana yang gagal pada eksperimen nomor 2, dan apa arti kegagalan tersebut?**

Yang gagal adalah test parameterized `hitungDendaSesuaiHariTerlambat` pada baris data selisih `-2` hari, dengan pesan `expected: <0> but was: <-2000>`. Artinya `hitungDenda` menghasilkan denda negatif ketika buku dikembalikan sebelum jatuh tempo. Aturan bisnisnya, anggota yang tepat waktu atau lebih cepat tidak dikenai denda (Rp0). `Math.max(0, ...)` adalah penjaga aturan itu, dan test dengan data batas `-2` yang menangkap kerusakannya.

**5. Apa manfaat menulis test lebih dahulu seperti pada latihan perpanjangan?**

- Test menjadi spesifikasi yang jelas: aturan perpanjangan sudah terdefinisi sebelum kode ditulis.
- Kita langsung tahu kapan pekerjaan selesai, yaitu ketika semua test lulus.
- Kode yang ditulis hanya sebatas yang dibutuhkan aturan sehingga tidak berlebihan.
- Perubahan di masa depan aman karena regresi langsung terlihat.
- Menulis test lebih dulu memaksa kita memikirkan kasus batas, misalnya perpanjangan tepat pada hari jatuh tempo.

---

## 4. Deklarasi Penggunaan AI

- **Alat yang dipakai:** Claude (Anthropic).
- **Keperluan:**
  - Membantu menyusun draf method `perpanjang` pada `PeminjamanService`.
  - Membantu menelusuri error build (file test salah folder dan struktur Test Packages).
  - Membantu menyusun draf README, termasuk penjelasan eksperimen dan jawaban refleksi.
- **Yang saya kerjakan sendiri:** memasang dan menjalankan proyek, memindahkan file test ke Test Packages, menjalankan seluruh test dan keempat eksperimen di komputer saya, mengambil tangkapan layar, serta memeriksa dan mencocokkan isi catatan ini dengan hasil yang saya dapatkan.
