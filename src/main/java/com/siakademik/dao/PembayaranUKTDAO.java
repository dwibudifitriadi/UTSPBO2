package com.siakademik.dao;

import com.siakademik.config.DatabaseConnection;
import com.siakademik.model.PembayaranUKT;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO untuk Pembayaran UKT
 */
public class PembayaranUKTDAO {

    public static List<PembayaranUKT> getAll() {
        List<PembayaranUKT> list = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran_ukt ORDER BY tahun_akademik DESC, semester ASC, nim ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToPembayaranUKT(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all Pembayaran UKT: " + e.getMessage());
        }
        return list;
    }

    public static boolean create(PembayaranUKT pembayaran) {
        String sql = "INSERT INTO pembayaran_ukt (nim, semester, tahun_akademik, status_lunas, tanggal_bayar) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pembayaran.getNim());
            stmt.setInt(2, pembayaran.getSemester());
            stmt.setString(3, pembayaran.getTahunAkademik());
            stmt.setBoolean(4, pembayaran.isStatusLunas());
            stmt.setObject(5, pembayaran.getTanggalBayar() != null ?
                          new java.sql.Date(pembayaran.getTanggalBayar().getTime()) : null);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating Pembayaran UKT: " + e.getMessage());
            return false;
        }
    }

    public static PembayaranUKT getById(int id) {
        String sql = "SELECT * FROM pembayaran_ukt WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToPembayaranUKT(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting Pembayaran UKT: " + e.getMessage());
        }
        return null;
    }

    public static PembayaranUKT getByNimAndSemester(String nim, int semester, String tahunAkademik) {
        String sql = "SELECT * FROM pembayaran_ukt WHERE nim = ? AND semester = ? AND tahun_akademik = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nim);
            stmt.setInt(2, semester);
            stmt.setString(3, tahunAkademik);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToPembayaranUKT(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting Pembayaran UKT: " + e.getMessage());
        }
        return null;
    }

    public static List<PembayaranUKT> getByNim(String nim) {
        List<PembayaranUKT> list = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran_ukt WHERE nim = ? ORDER BY semester ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nim);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToPembayaranUKT(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting Pembayaran UKT: " + e.getMessage());
        }
        return list;
    }

    public static List<PembayaranUKT> getBySemester(int semester, String tahunAkademik) {
        List<PembayaranUKT> list = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran_ukt WHERE semester = ? AND tahun_akademik = ? ORDER BY nim ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, semester);
            stmt.setString(2, tahunAkademik);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToPembayaranUKT(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting Pembayaran UKT: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(PembayaranUKT pembayaran) {
        String sql = "UPDATE pembayaran_ukt SET status_lunas = ?, tanggal_bayar = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, pembayaran.isStatusLunas());
            stmt.setObject(2, pembayaran.getTanggalBayar() != null ?
                          new java.sql.Date(pembayaran.getTanggalBayar().getTime()) : null);
            stmt.setInt(3, pembayaran.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating Pembayaran UKT: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(int id) {
        String sql = "DELETE FROM pembayaran_ukt WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting Pembayaran UKT: " + e.getMessage());
            return false;
        }
    }

    public static boolean isLunas(String nim, int semester, String tahunAkademik) {
        PembayaranUKT pembayaran = getByNimAndSemester(nim, semester, tahunAkademik);
        return pembayaran != null && pembayaran.isStatusLunas();
    }

    public static boolean upsertStatus(String nim, int semester, String tahunAkademik, boolean statusLunas) {
        PembayaranUKT existing = getByNimAndSemester(nim, semester, tahunAkademik);
        java.util.Date tanggalBayar = statusLunas ? new java.util.Date() : null;

        if (existing != null) {
            existing.setStatusLunas(statusLunas);
            existing.setTanggalBayar(tanggalBayar);
            return update(existing);
        }

        PembayaranUKT baru = new PembayaranUKT(nim, semester, tahunAkademik, statusLunas);
        baru.setTanggalBayar(tanggalBayar);
        return create(baru);
    }

    private static PembayaranUKT mapResultSetToPembayaranUKT(ResultSet rs) throws SQLException {
        PembayaranUKT pembayaran = new PembayaranUKT();
        pembayaran.setId(rs.getInt("id"));
        pembayaran.setNim(rs.getString("nim"));
        pembayaran.setSemester(rs.getInt("semester"));
        pembayaran.setTahunAkademik(rs.getString("tahun_akademik"));
        pembayaran.setStatusLunas(rs.getBoolean("status_lunas"));
        pembayaran.setTanggalBayar(rs.getDate("tanggal_bayar") != null ?
                                   new java.util.Date(rs.getDate("tanggal_bayar").getTime()) : null);
        pembayaran.setCreatedAt(rs.getTimestamp("created_at"));
        return pembayaran;
    }
}

