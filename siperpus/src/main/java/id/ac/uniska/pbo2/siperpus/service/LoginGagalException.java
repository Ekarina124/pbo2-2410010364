package id.ac.uniska.pbo2.siperpus.service;

/** Login ditolak karena isian kosong atau username dan kata sandi tidak cocok. */
public class LoginGagalException extends Exception {

    public LoginGagalException(String pesan) {
        super(pesan);
    }
}
