package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Pengguna;
import id.ac.uniska.pbo2.siperpus.service.AutentikasiService;
import id.ac.uniska.pbo2.siperpus.service.LoginGagalException;
import id.ac.uniska.pbo2.siperpus.view.DialogLogin;
import java.util.Arrays;

/** Menangani form login dan membatasi jumlah percobaan yang gagal. */
public class LoginController {

    static final int BATAS_PERCOBAAN = 3;

    private final AutentikasiService service;
    private final DialogLogin view;
    private int jumlahGagal = 0;
    private Pengguna pengguna;

    public LoginController(AutentikasiService service, DialogLogin view) {
        this.service = service;
        this.view = view;
        view.getMasukButton().addActionListener(e -> masuk());
    }

    /** Menampilkan form dan menunggu. Mengembalikan null jika login dibatalkan atau gagal. */
    public Pengguna tampilkan() {
        view.setVisible(true);
        return pengguna;
    }

    private void masuk() {
        char[] kataSandi = view.getKataSandi();
        try {
            pengguna = service.login(view.getUsername(), kataSandi);
            view.dispose();
        } catch (LoginGagalException e) {
            jumlahGagal++;
            if (jumlahGagal >= BATAS_PERCOBAAN) {
                view.tampilkanKesalahan("Login gagal " + BATAS_PERCOBAAN
                        + " kali. Aplikasi ditutup.");
                view.dispose();
            } else {
                view.tampilkanPesan(e.getMessage() + " Sisa percobaan: "
                        + (BATAS_PERCOBAAN - jumlahGagal) + ".");
                view.kosongkanKataSandi();
            }
        } catch (DataAksesException e) {
            view.tampilkanKesalahan("Database tidak dapat dihubungi. Pastikan MySQL aktif.\n\n"
                    + "Detail: " + e.getCause().getMessage());
        } finally {
            Arrays.fill(kataSandi, '\0'); // hapus kata sandi dari memori
        }
    }
}
