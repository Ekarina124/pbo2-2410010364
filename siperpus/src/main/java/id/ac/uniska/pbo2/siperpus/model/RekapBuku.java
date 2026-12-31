package id.ac.uniska.pbo2.siperpus.model;

/** Satu baris ringkasan peminjaman per buku hasil GROUP BY. */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {
}
