package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.util.Format;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Model tabel untuk menampilkan daftar baris laporan peminjaman. */
public class BarisLaporanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "ID", "NPM", "Anggota", "Kode", "Judul Buku",
        "Tgl Pinjam", "Jatuh Tempo", "Tgl Kembali", "Denda", "Status"
    };

    private List<BarisLaporan> data = List.of();
    private LocalDate acuan = LocalDate.now();

    public void setData(List<BarisLaporan> data, LocalDate acuan) {
        this.data = data == null ? List.of() : data;
        this.acuan = acuan == null ? LocalDate.now() : acuan;
        fireTableDataChanged();
    }

    public BarisLaporan getBaris(int rowIndex) {
        return data.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int column) {
        return KOLOM[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == 0) {
            return Integer.class;
        }
        if (columnIndex == 8) {
            return Long.class;
        }
        return String.class;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        BarisLaporan b = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> b.idPeminjaman();
            case 1 -> b.npm();
            case 2 -> b.namaAnggota();
            case 3 -> b.kodeBuku();
            case 4 -> b.judulBuku();
            case 5 -> Format.tanggal(b.tanggalPinjam());
            case 6 -> Format.tanggal(b.jatuhTempo());
            case 7 -> Format.tanggal(b.tanggalKembali());
            case 8 -> b.denda();
            case 9 -> b.status(acuan);
            default -> "";
        };
    }
}
