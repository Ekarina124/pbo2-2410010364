package id.ac.uniska.pbo2.siperpus.service;

import id.ac.uniska.pbo2.siperpus.dao.PenggunaDao;
import id.ac.uniska.pbo2.siperpus.model.Pengguna;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HexFormat;

/**
 * Memeriksa username dan kata sandi lewat hash SHA-256.
 * Aplikasi sungguhan sebaiknya memakai hash lambat bergaram seperti bcrypt atau Argon2.
 */
public class AutentikasiService {

    private final PenggunaDao dao;

    public AutentikasiService(PenggunaDao dao) {
        this.dao = dao;
    }

    public Pengguna login(String username, char[] kataSandi) throws LoginGagalException {
        if (username == null || username.isBlank() || kataSandi == null || kataSandi.length == 0) {
            throw new LoginGagalException("Username dan kata sandi wajib diisi.");
        }
        Pengguna pengguna = dao.cariDenganHash(username.trim(), hash(kataSandi));
        if (pengguna == null) {
            // Pesan sengaja tidak menyebutkan bagian mana yang salah
            throw new LoginGagalException("Username atau kata sandi salah.");
        }
        return pengguna;
    }

    /** Hash SHA-256 64 karakter heksadesimal, sama dengan SHA2(teks, 256) di MySQL. */
    public static String hash(char[] kataSandi) {
        ByteBuffer buffer = StandardCharsets.UTF_8.encode(CharBuffer.wrap(kataSandi));
        byte[] data = new byte[buffer.remaining()];
        buffer.get(data);
        try {
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(sha256.digest(data));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritma SHA-256 tidak tersedia", e);
        } finally {
            Arrays.fill(data, (byte) 0); // hapus salinan kata sandi dari memori
        }
    }
}
