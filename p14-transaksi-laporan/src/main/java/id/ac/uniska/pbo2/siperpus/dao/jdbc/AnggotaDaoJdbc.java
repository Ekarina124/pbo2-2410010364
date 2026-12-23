package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Implementasi AnggotaDao menggunakan JDBC MySQL. */
public class AnggotaDaoJdbc implements AnggotaDao {

    @Override
    public Anggota tambah(Anggota a) {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, a.npm());
            ps.setString(2, a.nama());
            ps.setString(3, a.prodi());
            ps.setString(4, a.email());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return a.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal disimpan.", e);
        }
    }

    @Override
    public Anggota cariId(int id) {
        String sql = "SELECT id, npm, nama, prodi, email FROM anggota WHERE id = ?";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? petakan(rs) : null;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dibaca.", e);
        }
    }

    @Override
    public Anggota cariNpm(String npm) {
        String sql = "SELECT id, npm, nama, prodi, email FROM anggota WHERE npm = ?";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? petakan(rs) : null;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dibaca.", e);
        }
    }

    @Override
    public List<Anggota> semua() {
        String sql = "SELECT id, npm, nama, prodi, email FROM anggota ORDER BY npm";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            List<Anggota> hasil = new ArrayList<>();
            while (rs.next()) {
                hasil.add(petakan(rs));
            }
            return hasil;
        } catch (SQLException e) {
            throw new DataAksesException("Daftar anggota gagal dibaca.", e);
        }
    }

    @Override
    public List<Anggota> cari(String kataKunci) {
        String sql = "SELECT id, npm, nama, prodi, email FROM anggota "
                + "WHERE npm LIKE ? OR nama LIKE ? ORDER BY npm";
        String pola = "%" + kataKunci + "%";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pola);
            ps.setString(2, pola);
            try (ResultSet rs = ps.executeQuery()) {
                List<Anggota> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(petakan(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Pencarian anggota gagal.", e);
        }
    }

    @Override
    public void ubah(Anggota a) {
        String sql = "UPDATE anggota SET npm = ?, nama = ?, prodi = ?, email = ? WHERE id = ?";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.npm());
            ps.setString(2, a.nama());
            ps.setString(3, a.prodi());
            ps.setString(4, a.email());
            ps.setInt(5, a.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal diperbarui.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM anggota WHERE id = ?";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal dihapus.", e);
        }
    }

    private Anggota petakan(ResultSet rs) throws SQLException {
        return new Anggota(
                rs.getInt("id"),
                rs.getString("npm"),
                rs.getString("nama"),
                rs.getString("prodi"),
                rs.getString("email"));
    }
}
