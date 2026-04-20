package com.siakademik.model;

import java.util.Date;

/**
 * Model untuk Pembayaran UKT
 */
public class PembayaranUKT {
    private int id;
    private String nim;
    private int semester;
    private String tahunAkademik;
    private boolean statusLunas;
    private Date tanggalBayar;
    private Date createdAt;

    // Constructor
    public PembayaranUKT() {
    }

    public PembayaranUKT(String nim, int semester, String tahunAkademik, boolean statusLunas) {
        this.nim = nim;
        this.semester = semester;
        this.tahunAkademik = tahunAkademik;
        this.statusLunas = statusLunas;
    }

    // Getters dan Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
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

    public boolean isStatusLunas() {
        return statusLunas;
    }

    public void setStatusLunas(boolean statusLunas) {
        this.statusLunas = statusLunas;
    }

    public Date getTanggalBayar() {
        return tanggalBayar;
    }

    public void setTanggalBayar(Date tanggalBayar) {
        this.tanggalBayar = tanggalBayar;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "PembayaranUKT{" +
                "id=" + id +
                ", nim='" + nim + '\'' +
                ", semester=" + semester +
                ", statusLunas=" + statusLunas +
                '}';
    }
}

