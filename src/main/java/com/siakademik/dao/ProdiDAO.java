package com.siakademik.dao;

import com.siakademik.config.DatabaseConnection;
import com.siakademik.model.Prodi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO untuk Prodi
 */
public class ProdiDAO {

    public static boolean create(Prodi prodi) {
        String sql = "INSERT INTO prodi (kode_prodi, nama_prodi, kode_kelas, kode_dosen_prodi) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, prodi.getKodeProdi());
            stmt.setString(2, prodi.getNamaProdi());
            stmt.setString(3, prodi.getKodeKelas());
            stmt.setString(4, prodi.getKodeDosenProdi());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating prodi: " + e.getMessage());
            return false;
        }
    }

    public static Prodi getByKodeProdi(String kodeProdi) {
        String sql = "SELECT * FROM prodi WHERE kode_prodi = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeProdi);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToProdi(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting prodi: " + e.getMessage());
        }
        return null;
    }

    public static List<Prodi> getAll() {
        List<Prodi> list = new ArrayList<>();
        String sql = "SELECT * FROM prodi ORDER BY kode_prodi ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToProdi(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all prodi: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(Prodi prodi) {
        String sql = "UPDATE prodi SET nama_prodi = ?, kode_kelas = ?, kode_dosen_prodi = ? WHERE kode_prodi = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, prodi.getNamaProdi());
            stmt.setString(2, prodi.getKodeKelas());
            stmt.setString(3, prodi.getKodeDosenProdi());
            stmt.setString(4, prodi.getKodeProdi());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating prodi: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(String kodeProdi) {
        String sql = "DELETE FROM prodi WHERE kode_prodi = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeProdi);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting prodi: " + e.getMessage());
            return false;
        }
    }

    private static Prodi mapResultSetToProdi(ResultSet rs) throws SQLException {
        Prodi prodi = new Prodi();
        prodi.setKodeProdi(rs.getString("kode_prodi"));
        prodi.setNamaProdi(rs.getString("nama_prodi"));
        prodi.setKodeKelas(rs.getString("kode_kelas"));
        prodi.setKodeDosenProdi(rs.getString("kode_dosen_prodi"));
        prodi.setCreatedAt(rs.getTimestamp("created_at"));
        return prodi;
    }
}

