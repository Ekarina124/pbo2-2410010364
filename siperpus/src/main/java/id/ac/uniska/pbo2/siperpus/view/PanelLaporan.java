package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.awt.print.PrinterException;
import java.io.File;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.TableModel;

/** Halaman laporan: daftar peminjaman dan rekap per buku. */
public class PanelLaporan extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model kedua JTable
    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

    /** Membuat panel baru. */
    public PanelLaporan() {
        initComponents();
        // Kode tambahan yang tidak tersedia di jendela Properties
        dariField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.getColumnModel().getColumn(1).setPreferredWidth(280);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        penyaringPanel = new javax.swing.JPanel();
        dariLabel = new javax.swing.JLabel();
        dariField = new javax.swing.JTextField();
        sampaiLabel = new javax.swing.JLabel();
        sampaiField = new javax.swing.JTextField();
        statusPilihLabel = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        tampilkanButton = new javax.swing.JButton();
        jenisLaporanTab = new javax.swing.JTabbedPane();
        daftarScrollPane = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        rekapScrollPane = new javax.swing.JScrollPane();
        rekapTable = new javax.swing.JTable();
        bawahPanel = new javax.swing.JPanel();
        ringkasanLabel = new javax.swing.JLabel();
        tombolPanel = new javax.swing.JPanel();
        eksporButton = new javax.swing.JButton();
        cetakButton = new javax.swing.JButton();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));
        penyaringPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        dariLabel.setText("Tanggal pinjam dari");
        penyaringPanel.add(dariLabel);
        dariField.setColumns(10);
        penyaringPanel.add(dariField);
        sampaiLabel.setText("sampai");
        penyaringPanel.add(sampaiLabel);
        sampaiField.setColumns(10);
        penyaringPanel.add(sampaiField);
        statusPilihLabel.setText("Status");
        penyaringPanel.add(statusPilihLabel);
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(StatusPeminjaman.values()));
        penyaringPanel.add(statusCombo);
        tampilkanButton.setText("Tampilkan");
        penyaringPanel.add(tampilkanButton);
        add(penyaringPanel, java.awt.BorderLayout.NORTH);
        peminjamanTable.setModel(peminjamanModel);
        daftarScrollPane.setViewportView(peminjamanTable);
        jenisLaporanTab.addTab("Daftar Peminjaman", daftarScrollPane);
        rekapTable.setModel(rekapModel);
        rekapScrollPane.setViewportView(rekapTable);
        jenisLaporanTab.addTab("Rekap per Buku", rekapScrollPane);
        add(jenisLaporanTab, java.awt.BorderLayout.CENTER);
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 0));
        ringkasanLabel.setText(" ");
        bawahPanel.add(ringkasanLabel, java.awt.BorderLayout.WEST);
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        eksporButton.setText("Ekspor CSV");
        tombolPanel.add(eksporButton);
        cetakButton.setText("Cetak");
        tombolPanel.add(cetakButton);
        bawahPanel.add(tombolPanel, java.awt.BorderLayout.EAST);
        add(bawahPanel, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    public JButton getTampilkanButton() {
        return tampilkanButton;
    }

    public JButton getEksporButton() {
        return eksporButton;
    }

    public JButton getCetakButton() {
        return cetakButton;
    }

    public String getDari() {
        return dariField.getText();
    }

    public String getSampai() {
        return sampaiField.getText();
    }

    public StatusPeminjaman getStatus() {
        return (StatusPeminjaman) statusCombo.getSelectedItem();
    }

    public String getJudulLaporanAktif() {
        return jenisLaporanTab.getTitleAt(jenisLaporanTab.getSelectedIndex());
    }

    public void setRentang(String dari, String sampai) {
        dariField.setText(dari);
        sampaiField.setText(sampai);
    }

    public void tampilkanLaporan(List<BarisLaporan> peminjaman, List<RekapBuku> rekap,
            LocalDate acuan) {
        peminjamanModel.setData(peminjaman, acuan);
        rekapModel.setData(rekap);
    }

    public void tampilkanRingkasan(String teks) {
        ringkasanLabel.setText(teks);
    }

    private JTable tabelAktif() {
        return jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanTable : rekapTable;
    }

    public TableModel getModelAktif() {
        return tabelAktif().getModel();
    }

    /** Mengembalikan null jika dibatalkan atau file lama tidak jadi ditimpa. */
    public Path pilihFileCsv(String namaAwal) {
        JFileChooser pemilih = new JFileChooser();
        pemilih.setSelectedFile(new File(namaAwal));
        if (pemilih.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        File file = pemilih.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getParentFile(), file.getName() + ".csv");
        }
        if (file.exists() && JOptionPane.showConfirmDialog(this,
                file.getName() + " sudah ada. Timpa file?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return null;
        }
        return file.toPath();
    }

    /** Mengembalikan false jika pencetakan dibatalkan. */
    public boolean cetakTabelAktif(String judul) throws PrinterException {
        return tabelAktif().print(JTable.PrintMode.FIT_WIDTH,
                new MessageFormat(judul), new MessageFormat("Halaman {0}"));
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel penyaringPanel;
    private javax.swing.JLabel dariLabel;
    private javax.swing.JTextField dariField;
    private javax.swing.JLabel sampaiLabel;
    private javax.swing.JTextField sampaiField;
    private javax.swing.JLabel statusPilihLabel;
    private javax.swing.JComboBox<StatusPeminjaman> statusCombo;
    private javax.swing.JButton tampilkanButton;
    private javax.swing.JTabbedPane jenisLaporanTab;
    private javax.swing.JScrollPane daftarScrollPane;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JScrollPane rekapScrollPane;
    private javax.swing.JTable rekapTable;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JLabel ringkasanLabel;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JButton eksporButton;
    private javax.swing.JButton cetakButton;
    // End of variables declaration//GEN-END:variables
}
