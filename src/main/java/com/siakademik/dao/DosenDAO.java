package com.siakademik.dao;

import com.siakademik.config.DatabaseConnection;
import com.siakademik.model.Dosen;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO untuk Dosen
 */
public class DosenDAO {

    public static boolean create(Dosen dosen) {
        String sql = "INSERT INTO dosen (kode_dosen, nama_dosen, keahlian, alamat, jabatan) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, dosen.getKodeDosen());
            stmt.setString(2, dosen.getNamaDosen());
            stmt.setString(3, dosen.getKeahlian());
            stmt.setString(4, dosen.getAlamat());
            stmt.setString(5, dosen.getJabatan());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating dosen: " + e.getMessage());
            return false;
        }
    }

    public static Dosen getByKodeDosen(String kodeDosen) {
        String sql = "SELECT * FROM dosen WHERE kode_dosen = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeDosen);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToDosen(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting dosen: " + e.getMessage());
        }
        return null;
    }

    public static List<Dosen> getAll() {
        List<Dosen> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen ORDER BY kode_dosen ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToDosen(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all dosen: " + e.getMessage());
        }
        return list;
    }

    public static List<Dosen> getByJabatan(String jabatan) {
        List<Dosen> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen WHERE jabatan = ? ORDER BY kode_dosen ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, jabatan);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToDosen(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting dosen by jabatan: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(Dosen dosen) {
        String sql = "UPDATE dosen SET nama_dosen = ?, keahlian = ?, alamat = ?, jabatan = ? WHERE kode_dosen = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, dosen.getNamaDosen());
            stmt.setString(2, dosen.getKeahlian());
            stmt.setString(3, dosen.getAlamat());
            stmt.setString(4, dosen.getJabatan());
            stmt.setString(5, dosen.getKodeDosen());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating dosen: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(String kodeDosen) {
        String sql = "DELETE FROM dosen WHERE kode_dosen = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeDosen);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting dosen: " + e.getMessage());
            return false;
        }
    }

    private static Dosen mapResultSetToDosen(ResultSet rs) throws SQLException {
        Dosen d = new Dosen();
        d.setKodeDosen(rs.getString("kode_dosen"));
        d.setNamaDosen(rs.getString("nama_dosen"));
        d.setKeahlian(rs.getString("keahlian"));
        d.setAlamat(rs.getString("alamat"));
        d.setJabatan(rs.getString("jabatan"));
        d.setCreatedAt(rs.getTimestamp("created_at"));
        return d;
    }
}

