package com.siakademik.model;

import java.util.Date;

/**
 * Model untuk Prodi (Program Studi)
 */
public class Prodi {
    private String kodeProdi;
    private String namaProdi;
    private String jenjang;
    private String kodeKelas;
    private String kodeDosenProdi;
    private Date createdAt;

    // Constructor
    public Prodi() {
    }

    public Prodi(String kodeProdi, String namaProdi, String jenjang) {
        this.kodeProdi = kodeProdi;
        this.namaProdi = namaProdi;
        this.jenjang = jenjang;
    }

    public Prodi(String kodeProdi, String namaProdi, String kodeKelas, String kodeDosenProdi) {
        this.kodeProdi = kodeProdi;
        this.namaProdi = namaProdi;
        this.kodeKelas = kodeKelas;
        this.kodeDosenProdi = kodeDosenProdi;
    }

    public Prodi(String kodeProdi, String namaProdi, String jenjang, String kodeKelas, String kodeDosenProdi) {
        this.kodeProdi = kodeProdi;
        this.namaProdi = namaProdi;
        this.jenjang = jenjang;
        this.kodeKelas = kodeKelas;
        this.kodeDosenProdi = kodeDosenProdi;
    }

    public Prodi(String kodeProdi, String namaProdi, String jenjang, String kodeKelas, String kodeDosenProdi, Date createdAt) {
        this.kodeProdi = kodeProdi;
        this.namaProdi = namaProdi;
        this.jenjang = jenjang;
        this.kodeKelas = kodeKelas;
        this.kodeDosenProdi = kodeDosenProdi;
        this.createdAt = createdAt;
    }

    // Getters dan Setters
    public String getKodeProdi() {
        return kodeProdi;
    }

    public void setKodeProdi(String kodeProdi) {
        this.kodeProdi = kodeProdi;
    }

    public String getNamaProdi() {
        return namaProdi;
    }

    public void setNamaProdi(String namaProdi) {
        this.namaProdi = namaProdi;
    }

    public String getJenjang() {
        return jenjang;
    }

    public void setJenjang(String jenjang) {
        this.jenjang = jenjang;
    }

    public String getKodeKelas() {
        return kodeKelas;
    }

    public void setKodeKelas(String kodeKelas) {
        this.kodeKelas = kodeKelas;
    }

    public String getKodeDosenProdi() {
        return kodeDosenProdi;
    }

    public void setKodeDosenProdi(String kodeDosenProdi) {
        this.kodeDosenProdi = kodeDosenProdi;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Prodi{" +
                "kodeProdi='" + kodeProdi + '\'' +
                ", namaProdi='" + namaProdi + '\'' +
                ", jenjang='" + jenjang + '\'' +
                '}';
    }
}
