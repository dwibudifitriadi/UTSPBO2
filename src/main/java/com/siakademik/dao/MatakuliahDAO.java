package com.siakademik.dao;

import com.siakademik.config.DatabaseConnection;
import com.siakademik.model.Matakuliah;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO untuk Matakuliah
 */
public class MatakuliahDAO {

    public static boolean create(Matakuliah mk) {
        String sql = "INSERT INTO matakuliah (kode_mk, nama_mk, sks, semester, kode_prodi) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, mk.getKodeMK());
            stmt.setString(2, mk.getNamaMK());
            stmt.setInt(3, mk.getSks());
            stmt.setInt(4, mk.getSemester());
            stmt.setString(5, mk.getKodeProdi());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating matakuliah: " + e.getMessage());
            return false;
        }
    }

    public static Matakuliah getByKodeMK(String kodeMK) {
        String sql = "SELECT * FROM matakuliah WHERE kode_mk = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeMK);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToMatakuliah(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting matakuliah: " + e.getMessage());
        }
        return null;
    }

    public static List<Matakuliah> getAll() {
        List<Matakuliah> list = new ArrayList<>();
        String sql = "SELECT * FROM matakuliah ORDER BY semester, kode_mk ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToMatakuliah(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all matakuliah: " + e.getMessage());
        }
        return list;
    }

    public static List<Matakuliah> getBySemester(int semester) {
        List<Matakuliah> list = new ArrayList<>();
        String sql = "SELECT * FROM matakuliah WHERE semester = ? ORDER BY kode_mk ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, semester);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToMatakuliah(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting matakuliah by semester: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(Matakuliah mk) {
        String sql = "UPDATE matakuliah SET nama_mk = ?, sks = ?, semester = ?, kode_prodi = ? WHERE kode_mk = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, mk.getNamaMK());
            stmt.setInt(2, mk.getSks());
            stmt.setInt(3, mk.getSemester());
            stmt.setString(4, mk.getKodeProdi());
            stmt.setString(5, mk.getKodeMK());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating matakuliah: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(String kodeMK) {
        String sql = "DELETE FROM matakuliah WHERE kode_mk = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeMK);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting matakuliah: " + e.getMessage());
            return false;
        }
    }

    private static Matakuliah mapResultSetToMatakuliah(ResultSet rs) throws SQLException {
        Matakuliah mk = new Matakuliah();
        mk.setKodeMK(rs.getString("kode_mk"));
        mk.setNamaMK(rs.getString("nama_mk"));
        mk.setSks(rs.getInt("sks"));
        mk.setSemester(rs.getInt("semester"));
        mk.setKodeProdi(rs.getString("kode_prodi"));
        mk.setCreatedAt(rs.getTimestamp("created_at"));
        return mk;
    }
}

