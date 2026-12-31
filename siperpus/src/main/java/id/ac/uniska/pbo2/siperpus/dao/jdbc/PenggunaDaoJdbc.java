package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.PenggunaDao;
import id.ac.uniska.pbo2.siperpus.model.Pengguna;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Implementasi PenggunaDao dengan MySQL. */
public class PenggunaDaoJdbc implements PenggunaDao {

    @Override
    public Pengguna cariDenganHash(String username, String hashKataSandi) {
        String sql = "SELECT id, username, nama FROM pengguna "
                + "WHERE username = ? AND password_hash = ?";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hashKataSandi);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new Pengguna(rs.getInt("id"), rs.getString("username"),
                        rs.getString("nama"));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data pengguna gagal dibaca.", e);
        }
    }
}
