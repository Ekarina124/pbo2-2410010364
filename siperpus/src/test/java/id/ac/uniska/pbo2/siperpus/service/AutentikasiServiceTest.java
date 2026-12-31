package id.ac.uniska.pbo2.siperpus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import id.ac.uniska.pbo2.siperpus.dao.PenggunaDao;
import id.ac.uniska.pbo2.siperpus.model.Pengguna;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AutentikasiServiceTest {

    /** Nilai baku SHA-256 untuk teks "abc" dari standar FIPS 180-2. */
    private static final String HASH_ABC =
            "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad";

    private AutentikasiService service;

    @BeforeEach
    void siapkan() {
        String hashAdmin = AutentikasiService.hash("admin123".toCharArray());
        PenggunaDao daoPalsu = (username, hash) ->
                username.equals("admin") && hash.equals(hashAdmin)
                ? new Pengguna(1, "admin", "Administrator") : null;
        service = new AutentikasiService(daoPalsu);
    }

    @Test
    void hashSesuaiStandarSha256() {
        assertEquals(HASH_ABC, AutentikasiService.hash("abc".toCharArray()));
    }

    @Test
    void loginBerhasilDenganSpasiDiUsername() throws LoginGagalException {
        Pengguna pengguna = service.login(" admin ", "admin123".toCharArray());
        assertEquals("Administrator", pengguna.nama());
    }

    @Test
    void kataSandiSalahDitolak() {
        LoginGagalException e = assertThrows(LoginGagalException.class,
                () -> service.login("admin", "salah".toCharArray()));
        assertEquals("Username atau kata sandi salah.", e.getMessage());
    }

    @Test
    void isianKosongDitolak() {
        assertThrows(LoginGagalException.class, () -> service.login("", new char[0]));
        assertThrows(LoginGagalException.class, () -> service.login("admin", new char[0]));
    }
}
