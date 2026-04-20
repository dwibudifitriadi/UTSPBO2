package com.siakademik.dao;

import com.siakademik.config.DatabaseConnection;
import com.siakademik.model.Mahasiswa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO untuk Mahasiswa
 */
public class MahasiswaDAO {

    public static boolean create(Mahasiswa mahasiswa) {
        String sql = "INSERT INTO mahasiswa (nim, nama, jenis_kelamin, alamat, prodi, kode_prodi, kode_kelas, kode_dosen_wali, angkatan, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, mahasiswa.getNim());
            stmt.setString(2, mahasiswa.getNama());
            stmt.setString(3, mahasiswa.getJenisKelamin());
            stmt.setString(4, mahasiswa.getAlamat());
            stmt.setString(5, mahasiswa.getProdi());
            stmt.setString(6, mahasiswa.getKodeProdi());
            stmt.setString(7, mahasiswa.getKodeKelas());
            stmt.setString(8, mahasiswa.getKodeDosenWali());
            stmt.setInt(9, mahasiswa.getAngkatan());
            stmt.setString(10, mahasiswa.getStatus());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating mahasiswa: " + e.getMessage());
            return false;
        }
    }

    public static Mahasiswa getByNim(String nim) {
        String sql = "SELECT * FROM mahasiswa WHERE nim = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nim);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToMahasiswa(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting mahasiswa: " + e.getMessage());
        }
        return null;
    }

    public static List<Mahasiswa> getAll() {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa ORDER BY nim ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToMahasiswa(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all mahasiswa: " + e.getMessage());
        }
        return list;
    }

    public static List<Mahasiswa> getByProdi(String kodeProdi) {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa WHERE kode_prodi = ? ORDER BY nim ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeProdi);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToMahasiswa(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting mahasiswa by prodi: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(Mahasiswa mahasiswa) {
        String sql = "UPDATE mahasiswa SET nama = ?, jenis_kelamin = ?, alamat = ?, prodi = ?, kode_prodi = ?, " +
                     "kode_kelas = ?, kode_dosen_wali = ?, angkatan = ?, status = ? WHERE nim = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, mahasiswa.getNama());
            stmt.setString(2, mahasiswa.getJenisKelamin());
            stmt.setString(3, mahasiswa.getAlamat());
            stmt.setString(4, mahasiswa.getProdi());
            stmt.setString(5, mahasiswa.getKodeProdi());
            stmt.setString(6, mahasiswa.getKodeKelas());
            stmt.setString(7, mahasiswa.getKodeDosenWali());
            stmt.setInt(8, mahasiswa.getAngkatan());
            stmt.setString(9, mahasiswa.getStatus());
            stmt.setString(10, mahasiswa.getNim());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating mahasiswa: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(String nim) {
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nim);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting mahasiswa: " + e.getMessage());
            return false;
        }
    }

    private static Mahasiswa mapResultSetToMahasiswa(ResultSet rs) throws SQLException {
        Mahasiswa m = new Mahasiswa();
        m.setNim(rs.getString("nim"));
        m.setNama(rs.getString("nama"));
        m.setJenisKelamin(rs.getString("jenis_kelamin"));
        m.setAlamat(rs.getString("alamat"));
        m.setProdi(rs.getString("prodi"));
        m.setKodeProdi(rs.getString("kode_prodi"));
        m.setKodeKelas(rs.getString("kode_kelas"));
        m.setKodeDosenWali(rs.getString("kode_dosen_wali"));
        m.setAngkatan(rs.getInt("angkatan"));
        m.setStatus(rs.getString("status"));
        m.setCreatedAt(rs.getTimestamp("created_at"));
        return m;
    }
}

