package com.siakademik.model;

import java.util.Date;

/**
 * Model untuk Nilai
 */
public class Nilai {
    private int id;
    private int krsId;
    private String nim;
    private String kodeMK;
    private int pengampuId;
    private int semester;
    private String tahunAkademik;
    private double nilaiAbsensi;
    private double nilaiTugas;
    private double nilaiKuis;
    private double nilaiUTS;
    private double nilaiUAS;
    private double nilaiAkhir;
    private String nilaiHuruf;
    private double bobot;
    private Integer createdBy;
    private Date createdAt;
    private Date updatedAt;

    // Constructor
    public Nilai() {
    }

    public Nilai(int krsId, String nim, String kodeMK, int pengampuId, int semester, String tahunAkademik) {
        this.krsId = krsId;
        this.nim = nim;
        this.kodeMK = kodeMK;
        this.pengampuId = pengampuId;
        this.semester = semester;
        this.tahunAkademik = tahunAkademik;
    }

    public static String normalizeNilaiHuruf(String nilaiHuruf) {
        if (nilaiHuruf == null) {
            return "E";
        }

        String normalized = nilaiHuruf.trim().toUpperCase();
        if ("A".equals(normalized) || "B".equals(normalized) || "C".equals(normalized)
                || "D".equals(normalized) || "E".equals(normalized)) {
            return normalized;
        }
        return "E";
    }

    public static double bobotFromNilaiHuruf(String nilaiHuruf) {
        String huruf = normalizeNilaiHuruf(nilaiHuruf);
        if ("A".equals(huruf)) {
            return 4.00;
        }
        if ("B".equals(huruf)) {
            return 3.00;
        }
        if ("C".equals(huruf)) {
            return 2.00;
        }
        if ("D".equals(huruf)) {
            return 1.00;
        }
        return 0.00;
    }

    public static double nilaiAkhirDariHuruf(String nilaiHuruf) {
        String huruf = normalizeNilaiHuruf(nilaiHuruf);
        if ("A".equals(huruf)) {
            return 90.00;
        }
        if ("B".equals(huruf)) {
            return 80.00;
        }
        if ("C".equals(huruf)) {
            return 70.00;
        }
        if ("D".equals(huruf)) {
            return 60.00;
        }
        return 40.00;
    }

    // Getters dan Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getKrsId() {
        return krsId;
    }

    public void setKrsId(int krsId) {
        this.krsId = krsId;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getKodeMK() {
        return kodeMK;
    }

    public void setKodeMK(String kodeMK) {
        this.kodeMK = kodeMK;
    }

    public int getPengampuId() {
        return pengampuId;
    }

    public void setPengampuId(int pengampuId) {
        this.pengampuId = pengampuId;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getTahunAkademik() {
        return tahunAkademik;
    }

    public void setTahunAkademik(String tahunAkademik) {
        this.tahunAkademik = tahunAkademik;
    }

    public double getNilaiAbsensi() {
        return nilaiAbsensi;
    }

    public void setNilaiAbsensi(double nilaiAbsensi) {
        this.nilaiAbsensi = nilaiAbsensi;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public void setNilaiTugas(double nilaiTugas) {
        this.nilaiTugas = nilaiTugas;
    }

    public double getNilaiKuis() {
        return nilaiKuis;
    }

    public void setNilaiKuis(double nilaiKuis) {
        this.nilaiKuis = nilaiKuis;
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public void setNilaiUTS(double nilaiUTS) {
        this.nilaiUTS = nilaiUTS;
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public void setNilaiUAS(double nilaiUAS) {
        this.nilaiUAS = nilaiUAS;
    }

    public double getNilaiAkhir() {
        return nilaiAkhir;
    }

    public void setNilaiAkhir(double nilaiAkhir) {
        this.nilaiAkhir = nilaiAkhir;
    }

    public String getNilaiHuruf() {
        return nilaiHuruf;
    }

    public void setNilaiHuruf(String nilaiHuruf) {
        this.nilaiHuruf = nilaiHuruf;
    }

    public double getBobot() {
        return bobot;
    }

    public void setBobot(double bobot) {
        this.bobot = bobot;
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
        return "Nilai{" +
                "id=" + id +
                ", nim='" + nim + '\'' +
                ", kodeMK='" + kodeMK + '\'' +
                ", nilaiAkhir=" + nilaiAkhir +
                ", nilaiHuruf='" + nilaiHuruf + '\'' +
                '}';
    }
}

