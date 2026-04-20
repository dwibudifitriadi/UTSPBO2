package com.siakademik.model;

import java.util.Date;

/**
 * Model untuk Dosen Pengampu (Many-to-Many relasi antara Dosen & Matakuliah)
 */
public class DosenPengampu {
    private int id;
    private String kodeDosen;
    private String kodeMK;
    private String tahunAkademik;
    private String kelas;
    private double bobotAbsensi;
    private double bobotTugas;
    private double bobotKuis;
    private double bobotUTS;
    private double bobotUAS;
    private Integer createdBy;
    private Date createdAt;
    private Date updatedAt;

    // Constructor
    public DosenPengampu() {
        applyDefaultBobot();
    }

    public DosenPengampu(String kodeDosen, String kodeMK, String tahunAkademik, String kelas) {
        this();
        this.kodeDosen = kodeDosen;
        this.kodeMK = kodeMK;
        this.tahunAkademik = tahunAkademik;
        this.kelas = kelas;
    }

    public DosenPengampu(String kodeDosen, String kodeMK, String tahunAkademik, String kelas,
                         double bobotAbsensi, double bobotTugas, double bobotKuis, double bobotUTS, double bobotUAS) {
        this.kodeDosen = kodeDosen;
        this.kodeMK = kodeMK;
        this.tahunAkademik = tahunAkademik;
        this.kelas = kelas;
        this.bobotAbsensi = bobotAbsensi;
        this.bobotTugas = bobotTugas;
        this.bobotKuis = bobotKuis;
        this.bobotUTS = bobotUTS;
        this.bobotUAS = bobotUAS;
    }

    private void applyDefaultBobot() {
        // Default absensi wajib 15%; komponen lain bisa disesuaikan admin/operator.
        this.bobotAbsensi = 15.0;
        this.bobotTugas = 25.0;
        this.bobotKuis = 20.0;
        this.bobotUTS = 20.0;
        this.bobotUAS = 20.0;
    }

    public boolean isTotalBobotValid() {
        double total = bobotAbsensi + bobotTugas + bobotKuis + bobotUTS + bobotUAS;
        return Math.abs(total - 100.0) < 0.01;
    }

    // Getters dan Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKodeDosen() {
        return kodeDosen;
    }

    public void setKodeDosen(String kodeDosen) {
        this.kodeDosen = kodeDosen;
    }

    public String getKodeMK() {
        return kodeMK;
    }

    public void setKodeMK(String kodeMK) {
        this.kodeMK = kodeMK;
    }

    public String getTahunAkademik() {
        return tahunAkademik;
    }

    public void setTahunAkademik(String tahunAkademik) {
        this.tahunAkademik = tahunAkademik;
    }

    public String getKelas() {
        return kelas;
    }

    public void setKelas(String kelas) {
        this.kelas = kelas;
    }

    public double getBobotAbsensi() {
        return bobotAbsensi;
    }

    public void setBobotAbsensi(double bobotAbsensi) {
        this.bobotAbsensi = bobotAbsensi;
    }

    public double getBobotTugas() {
        return bobotTugas;
    }

    public void setBobotTugas(double bobotTugas) {
        this.bobotTugas = bobotTugas;
    }

    public double getBobotKuis() {
        return bobotKuis;
    }

    public void setBobotKuis(double bobotKuis) {
        this.bobotKuis = bobotKuis;
    }

    public double getBobotUTS() {
        return bobotUTS;
    }

    public void setBobotUTS(double bobotUTS) {
        this.bobotUTS = bobotUTS;
    }

    public double getBobotUAS() {
        return bobotUAS;
    }

    public void setBobotUAS(double bobotUAS) {
        this.bobotUAS = bobotUAS;
    }

    public Integer getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Integer createdBy) {
        this.createdBy = createdBy;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "DosenPengampu{" +
                "id=" + id +
                ", kodeDosen='" + kodeDosen + '\'' +
                ", kodeMK='" + kodeMK + '\'' +
                '}';
    }
}

