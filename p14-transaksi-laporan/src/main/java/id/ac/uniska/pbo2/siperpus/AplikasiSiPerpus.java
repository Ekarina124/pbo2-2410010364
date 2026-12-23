package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.AnggotaController;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.controller.LaporanController;
import id.ac.uniska.pbo2.siperpus.controller.PeminjamanController;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.AnggotaDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.LaporanDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.PeminjamanDaoJdbc;
import id.ac.uniska.pbo2.siperpus.service.PeminjamanService;
import id.ac.uniska.pbo2.siperpus.view.JendelaUtama;
import id.ac.uniska.pbo2.siperpus.view.PanelAnggota;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import id.ac.uniska.pbo2.siperpus.view.PanelLaporan;
import id.ac.uniska.pbo2.siperpus.view.PanelPeminjaman;
import javax.swing.SwingUtilities;

/** Titik masuk aplikasi GUI SiPerpus. */
public class AplikasiSiPerpus {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            BukuDao bukuDao = new BukuDaoJdbc();
            AnggotaDao anggotaDao = new AnggotaDaoJdbc();
            PeminjamanDao peminjamanDao = new PeminjamanDaoJdbc();
            LaporanDao laporanDao = new LaporanDaoJdbc();
            PeminjamanService peminjamanService =
                    new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

            PanelBuku panelBuku = new PanelBuku();
            BukuController bukuController = new BukuController(bukuDao, panelBuku);

            PanelAnggota panelAnggota = new PanelAnggota();
            AnggotaController anggotaController = new AnggotaController(anggotaDao, panelAnggota);

            PanelPeminjaman panelPeminjaman = new PanelPeminjaman();
            PeminjamanController peminjamanController = new PeminjamanController(
                    peminjamanService, anggotaDao, bukuDao, laporanDao, panelPeminjaman);

            PanelLaporan panelLaporan = new PanelLaporan();
            LaporanController laporanController =
                    new LaporanController(laporanDao, panelLaporan);

            JendelaUtama jendela = new JendelaUtama("SiPerpus — Sistem Informasi Perpustakaan");
            jendela.tambahHalaman("Buku", panelBuku, bukuController::muatData);
            jendela.tambahHalaman("Anggota", panelAnggota, anggotaController::segarkan);
            jendela.tambahHalaman("Peminjaman", panelPeminjaman, peminjamanController::segarkan);
            jendela.tambahHalaman("Laporan", panelLaporan, laporanController::segarkan);

            jendela.setVisible(true);
        });
    }
}
