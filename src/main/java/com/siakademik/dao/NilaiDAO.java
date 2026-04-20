package com.siakademik.dao;

import com.siakademik.config.DatabaseConnection;
import com.siakademik.model.Nilai;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO untuk Nilai
 */
public class NilaiDAO {

    public static boolean existsByKrsId(int krsId) {
        String sql = "SELECT COUNT(*) FROM nilai WHERE krs_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, krsId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking existing Nilai by KRS: " + e.getMessage());
        }
        return false;
    }

    public static boolean create(Nilai nilai) {
        String sql = "INSERT INTO nilai (krs_id, nim, kode_mk, pengampu_id, semester, tahun_akademik, nilai_huruf, bobot, created_by) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        String normalizedHuruf = Nilai.normalizeNilaiHuruf(nilai.getNilaiHuruf());
        double bobot = Nilai.bobotFromNilaiHuruf(normalizedHuruf);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, nilai.getKrsId());
            stmt.setString(2, nilai.getNim());
            stmt.setString(3, nilai.getKodeMK());
            stmt.setInt(4, nilai.getPengampuId());
            stmt.setInt(5, nilai.getSemester());
            stmt.setString(6, nilai.getTahunAkademik());
            stmt.setString(7, normalizedHuruf);
            stmt.setDouble(8, bobot);
            stmt.setObject(9, nilai.getCreatedBy());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating Nilai: " + e.getMessage());
            return false;
        }
    }

    public static List<Nilai> getAll() {
        List<Nilai> list = new ArrayList<>();
        String sql = "SELECT * FROM nilai ORDER BY tahun_akademik DESC, semester ASC, nim ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToNilai(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all Nilai: " + e.getMessage());
        }
        return list;
    }

    public static Nilai getById(int id) {
        String sql = "SELECT * FROM nilai WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToNilai(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting Nilai: " + e.getMessage());
        }
        return null;
    }

    public static Nilai getByKrsId(int krsId) {
        String sql = "SELECT * FROM nilai WHERE krs_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, krsId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToNilai(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting Nilai: " + e.getMessage());
        }
        return null;
    }

    public static List<Nilai> getByNim(String nim) {
        List<Nilai> list = new ArrayList<>();
        String sql = "SELECT * FROM nilai WHERE nim = ? ORDER BY semester ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nim);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToNilai(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting Nilai: " + e.getMessage());
        }
        return list;
    }

    public static List<Nilai> getBySemester(int semester, String tahunAkademik) {
        List<Nilai> list = new ArrayList<>();
        String sql = "SELECT * FROM nilai WHERE semester = ? AND tahun_akademik = ? ORDER BY nim ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, semester);
            stmt.setString(2, tahunAkademik);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToNilai(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting Nilai: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(Nilai nilai) {
        String sql = "UPDATE nilai SET nilai_huruf = ?, bobot = ? WHERE id = ?";

        String normalizedHuruf = Nilai.normalizeNilaiHuruf(nilai.getNilaiHuruf());
        double bobot = Nilai.bobotFromNilaiHuruf(normalizedHuruf);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, normalizedHuruf);
            stmt.setDouble(2, bobot);
            stmt.setInt(3, nilai.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating Nilai: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(int id) {
        String sql = "DELETE FROM nilai WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting Nilai: " + e.getMessage());
            return false;
        }
    }

    private static Nilai mapResultSetToNilai(ResultSet rs) throws SQLException {
        Nilai nilai = new Nilai();
        nilai.setId(rs.getInt("id"));
        nilai.setKrsId(rs.getInt("krs_id"));
        nilai.setNim(rs.getString("nim"));
        nilai.setKodeMK(rs.getString("kode_mk"));
        nilai.setPengampuId(rs.getInt("pengampu_id"));
        nilai.setSemester(rs.getInt("semester"));
        nilai.setTahunAkademik(rs.getString("tahun_akademik"));
        nilai.setNilaiAbsensi(rs.getDouble("nilai_absensi"));
        nilai.setNilaiTugas(rs.getDouble("nilai_tugas"));
        nilai.setNilaiKuis(rs.getDouble("nilai_kuis"));
        nilai.setNilaiUTS(rs.getDouble("nilai_uts"));
        nilai.setNilaiUAS(rs.getDouble("nilai_uas"));
        nilai.setNilaiAkhir(rs.getDouble("nilai_akhir"));
        nilai.setNilaiHuruf(rs.getString("nilai_huruf"));
        nilai.setBobot(rs.getDouble("bobot"));
        nilai.setCreatedBy(rs.getObject("created_by") != null ? rs.getInt("created_by") : null);
        nilai.setCreatedAt(rs.getTimestamp("created_at"));
        nilai.setUpdatedAt(rs.getTimestamp("updated_at"));
        return nilai;
    }
}

