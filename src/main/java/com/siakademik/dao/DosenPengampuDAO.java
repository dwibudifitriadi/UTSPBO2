package com.siakademik.dao;

import com.siakademik.config.DatabaseConnection;
import com.siakademik.model.DosenPengampu;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO untuk relasi Dosen Pengampu (many-to-many dosen-matakuliah)
 */
public class DosenPengampuDAO {

    public static boolean create(DosenPengampu pengampu) {
        String sql = "INSERT INTO dosen_pengampu (kode_dosen, kode_mk, tahun_akademik, kelas, " +
                     "bobot_absensi, bobot_tugas, bobot_kuis, bobot_uts, bobot_uas, created_by) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pengampu.getKodeDosen());
            stmt.setString(2, pengampu.getKodeMK());
            stmt.setString(3, pengampu.getTahunAkademik());
            stmt.setString(4, pengampu.getKelas());
            stmt.setDouble(5, pengampu.getBobotAbsensi());
            stmt.setDouble(6, pengampu.getBobotTugas());
            stmt.setDouble(7, pengampu.getBobotKuis());
            stmt.setDouble(8, pengampu.getBobotUTS());
            stmt.setDouble(9, pengampu.getBobotUAS());
            stmt.setObject(10, pengampu.getCreatedBy());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating dosen_pengampu: " + e.getMessage());
            return false;
        }
    }

    public static boolean exists(String kodeDosen, String kodeMK, String tahunAkademik, String kelas) {
        String sql = "SELECT COUNT(*) FROM dosen_pengampu WHERE kode_dosen = ? AND kode_mk = ? AND tahun_akademik = ? AND kelas = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeDosen);
            stmt.setString(2, kodeMK);
            stmt.setString(3, tahunAkademik);
            stmt.setString(4, kelas);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking dosen_pengampu: " + e.getMessage());
        }
        return false;
    }

    public static DosenPengampu getById(int id) {
        String sql = "SELECT * FROM dosen_pengampu WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting dosen_pengampu by id: " + e.getMessage());
        }
        return null;
    }

    public static List<DosenPengampu> getAll() {
        List<DosenPengampu> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen_pengampu ORDER BY tahun_akademik DESC, kelas ASC, kode_mk ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all dosen_pengampu: " + e.getMessage());
        }
        return list;
    }

    public static List<DosenPengampu> getByKodeDosen(String kodeDosen) {
        List<DosenPengampu> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen_pengampu WHERE kode_dosen = ? ORDER BY tahun_akademik DESC, kelas ASC, kode_mk ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeDosen);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting dosen_pengampu by dosen: " + e.getMessage());
        }
        return list;
    }

    public static List<DosenPengampu> getByKodeMK(String kodeMK) {
        List<DosenPengampu> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen_pengampu WHERE kode_mk = ? ORDER BY tahun_akademik DESC, kelas ASC, kode_dosen ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, kodeMK);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting dosen_pengampu by matakuliah: " + e.getMessage());
        }
        return list;
    }

    public static List<DosenPengampu> getByTahunAkademik(String tahunAkademik) {
        List<DosenPengampu> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen_pengampu WHERE tahun_akademik = ? ORDER BY kelas ASC, kode_mk ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tahunAkademik);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting dosen_pengampu by tahun akademik: " + e.getMessage());
        }
        return list;
    }

    public static boolean updateBobot(DosenPengampu pengampu) {
        String sql = "UPDATE dosen_pengampu SET bobot_absensi = ?, bobot_tugas = ?, bobot_kuis = ?, " +
                     "bobot_uts = ?, bobot_uas = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, pengampu.getBobotAbsensi());
            stmt.setDouble(2, pengampu.getBobotTugas());
            stmt.setDouble(3, pengampu.getBobotKuis());
            stmt.setDouble(4, pengampu.getBobotUTS());
            stmt.setDouble(5, pengampu.getBobotUAS());
            stmt.setInt(6, pengampu.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating bobot dosen_pengampu: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(int id) {
        String sql = "DELETE FROM dosen_pengampu WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting dosen_pengampu: " + e.getMessage());
            return false;
        }
    }

    private static DosenPengampu mapResultSet(ResultSet rs) throws SQLException {
        DosenPengampu p = new DosenPengampu();
        p.setId(rs.getInt("id"));
        p.setKodeDosen(rs.getString("kode_dosen"));
        p.setKodeMK(rs.getString("kode_mk"));
        p.setTahunAkademik(rs.getString("tahun_akademik"));
        p.setKelas(rs.getString("kelas"));
        p.setBobotAbsensi(rs.getDouble("bobot_absensi"));
        p.setBobotTugas(rs.getDouble("bobot_tugas"));
        p.setBobotKuis(rs.getDouble("bobot_kuis"));
        p.setBobotUTS(rs.getDouble("bobot_uts"));
        p.setBobotUAS(rs.getDouble("bobot_uas"));
        p.setCreatedBy(rs.getObject("created_by") != null ? rs.getInt("created_by") : null);
        p.setCreatedAt(rs.getTimestamp("created_at"));
        p.setUpdatedAt(rs.getTimestamp("updated_at"));
        return p;
    }
}

