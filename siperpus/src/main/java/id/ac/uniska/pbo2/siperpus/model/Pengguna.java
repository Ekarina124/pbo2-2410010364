package id.ac.uniska.pbo2.siperpus.model;

/** Petugas yang berhasil login. Hash kata sandi sengaja tidak disimpan di object ini. */
public record Pengguna(int id, String username, String nama) {
}
