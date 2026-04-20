package com.siakademik.model;

import java.util.Date;

/**
 * Model untuk Mahasiswa
 */
public class Mahasiswa {
    private String nim;
    private String nama;
    private String jenisKelamin; // Laki-laki, Perempuan
    private String alamat;
    private String prodi;
    private String kodeProdi;
    private String kodeKelas;
    private String kodeDosenWali;
    private int angkatan;
    private String status; // AKTIF, NONAKTIF
    private Date createdAt;

    // Constructor
    public Mahasiswa() {
    }

    public Mahasiswa(String nim, String nama, String jenisKelamin, String alamat,
                     String prodi, String kodeProdi, String kodeKelas, String kodeDosenWali,
                     int angkatan, String status) {
        this.nim = nim;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.alamat = alamat;
        this.prodi = prodi;
        this.kodeProdi = kodeProdi;
        this.kodeKelas = kodeKelas;
        this.kodeDosenWali = kodeDosenWali;
        this.angkatan = angkatan;
        this.status = status;
    }

    // Getters dan Setters
    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getProdi() {
        return prodi;
    }

    public void setProdi(String prodi) {
        this.prodi = prodi;
    }

    public String getKodeProdi() {
        return kodeProdi;
    }

    public void setKodeProdi(String kodeProdi) {
        this.kodeProdi = kodeProdi;
    }

    public String getKodeKelas() {
        return kodeKelas;
    }

    public void setKodeKelas(String kodeKelas) {
        this.kodeKelas = kodeKelas;
    }

    public String getKodeDosenWali() {
        return kodeDosenWali;
    }

    public void setKodeDosenWali(String kodeDosenWali) {
        this.kodeDosenWali = kodeDosenWali;
    }

    public int getAngkatan() {
        return angkatan;
    }

    public void setAngkatan(int angkatan) {
        this.angkatan = angkatan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Mahasiswa{" +
                "nim='" + nim + '\'' +
                ", nama='" + nama + '\'' +
                ", prodi='" + prodi + '\'' +
                '}';
    }
}

