package com.siakademik.dao;

import com.siakademik.config.DatabaseConnection;
import com.siakademik.model.KRS;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO untuk KRS (Kartu Rencana Studi)
 */
public class KRSDAO {

    public static List<KRS> getAll() {
        List<KRS> list = new ArrayList<>();
        String sql = "SELECT * FROM krs ORDER BY tahun_akademik DESC, semester ASC, nim ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToKRS(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all KRS: " + e.getMessage());
        }
        return list;
    }

    public static boolean existsByNimKodeMKSemester(String nim, String kodeMK, int semester, String tahunAkademik) {
        String sql = "SELECT COUNT(*) FROM krs WHERE nim = ? AND kode_mk = ? AND semester = ? AND tahun_akademik = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nim);
            stmt.setString(2, kodeMK);
            stmt.setInt(3, semester);
            stmt.setString(4, tahunAkademik);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking existing KRS: " + e.getMessage());
        }
        return false;
    }

    public static int getTotalSksByNimSemesterTahun(String nim, int semester, String tahunAkademik) {
        String sql = "SELECT COALESCE(SUM(mk.sks), 0) AS total_sks " +
                     "FROM krs k JOIN matakuliah mk ON k.kode_mk = mk.kode_mk " +
                     "WHERE k.nim = ? AND k.semester = ? AND k.tahun_akademik = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nim);
            stmt.setInt(2, semester);
            stmt.setString(3, tahunAkademik);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("total_sks");
            }
        } catch (SQLException e) {
            System.err.println("Error getting total SKS KRS: " + e.getMessage());
        }
        return 0;
    }

    public static boolean create(KRS krs) {
        String sql = "INSERT INTO krs (nim, kode_mk, pengampu_id, semester, tahun_akademik, " +
                     "is_mengulang, ukt_lunas, acc_dosen_wali, acc_dosen_prodi, created_by) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, krs.getNim());
            stmt.setString(2, krs.getKodeMK());
            stmt.setInt(3, krs.getPengampuId());
            stmt.setInt(4, krs.getSemester());
            stmt.setString(5, krs.getTahunAkademik());
            stmt.setBoolean(6, krs.isMengulang());
            stmt.setBoolean(7, krs.isUktLunas());
            stmt.setBoolean(8, krs.isAccDosenWali());
            stmt.setBoolean(9, krs.isAccDosenProdi());
            stmt.setObject(10, krs.getCreatedBy());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating KRS: " + e.getMessage());
            return false;
        }
    }

    public static KRS getById(int id) {
        String sql = "SELECT * FROM krs WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToKRS(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting KRS: " + e.getMessage());
        }
        return null;
    }

    public static List<KRS> getByNim(String nim) {
        List<KRS> list = new ArrayList<>();
        String sql = "SELECT * FROM krs WHERE nim = ? ORDER BY semester ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nim);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToKRS(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting KRS: " + e.getMessage());
        }
        return list;
    }

    public static List<KRS> getBySemester(int semester, String tahunAkademik) {
        List<KRS> list = new ArrayList<>();
        String sql = "SELECT * FROM krs WHERE semester = ? AND tahun_akademik = ? ORDER BY nim ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, semester);
            stmt.setString(2, tahunAkademik);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToKRS(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting KRS: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(KRS krs) {
        String sql = "UPDATE krs SET is_mengulang = ?, ukt_lunas = ?, acc_dosen_wali = ?, " +
                     "acc_dosen_prodi = ?, acc_at = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, krs.isMengulang());
            stmt.setBoolean(2, krs.isUktLunas());
            stmt.setBoolean(3, krs.isAccDosenWali());
            stmt.setBoolean(4, krs.isAccDosenProdi());
            stmt.setTimestamp(5, new java.sql.Timestamp(krs.getAccAt().getTime()));
            stmt.setInt(6, krs.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating KRS: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(int id) {
        String sql = "DELETE FROM krs WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting KRS: " + e.getMessage());
            return false;
        }
    }

    private static KRS mapResultSetToKRS(ResultSet rs) throws SQLException {
        KRS krs = new KRS();
        krs.setId(rs.getInt("id"));
        krs.setNim(rs.getString("nim"));
        krs.setKodeMK(rs.getString("kode_mk"));
        krs.setPengampuId(rs.getInt("pengampu_id"));
        krs.setSemester(rs.getInt("semester"));
        krs.setTahunAkademik(rs.getString("tahun_akademik"));
        krs.setMengulang(rs.getBoolean("is_mengulang"));
        krs.setUktLunas(rs.getBoolean("ukt_lunas"));
        krs.setAccDosenWali(rs.getBoolean("acc_dosen_wali"));
        krs.setAccDosenProdi(rs.getBoolean("acc_dosen_prodi"));
        krs.setAccAt(rs.getTimestamp("acc_at"));
        krs.setCreatedBy(rs.getObject("created_by") != null ? rs.getInt("created_by") : null);
        krs.setCreatedAt(rs.getTimestamp("created_at"));
        return krs;
    }
}

