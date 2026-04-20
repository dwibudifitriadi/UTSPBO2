package com.siakademik.model;

import java.util.Date;

/**
 * Model untuk Dosen
 */
public class Dosen {
    private String kodeDosen;
    private String namaDosen;
    private String keahlian;
    private String alamat;
    private String jabatan; // DOSEN, DOSEN_WALI, KAPRODI
    private Date createdAt;

    // Constructor
    public Dosen() {
    }

    public Dosen(String kodeDosen, String namaDosen, String keahlian, String alamat, String jabatan) {
        this.kodeDosen = kodeDosen;
        this.namaDosen = namaDosen;
        this.keahlian = keahlian;
        this.alamat = alamat;
        this.jabatan = jabatan;
    }

    public Dosen(String kodeDosen, String namaDosen, String keahlian, String alamat, String jabatan, Date createdAt) {
        this.kodeDosen = kodeDosen;
        this.namaDosen = namaDosen;
        this.keahlian = keahlian;
        this.alamat = alamat;
        this.jabatan = jabatan;
        this.createdAt = createdAt;
    }

    // Getters dan Setters
    public String getKodeDosen() {
        return kodeDosen;
    }

    public void setKodeDosen(String kodeDosen) {
        this.kodeDosen = kodeDosen;
    }

    public String getNamaDosen() {
        return namaDosen;
    }

    public void setNamaDosen(String namaDosen) {
        this.namaDosen = namaDosen;
    }

    public String getKeahlian() {
        return keahlian;
    }

    public void setKeahlian(String keahlian) {
        this.keahlian = keahlian;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Dosen{" +
                "kodeDosen='" + kodeDosen + '\'' +
                ", namaDosen='" + namaDosen + '\'' +
                ", jabatan='" + jabatan + '\'' +
                '}';
    }
}

