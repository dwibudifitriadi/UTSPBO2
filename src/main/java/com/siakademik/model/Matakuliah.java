package com.siakademik.model;

import java.util.Date;

/**
 * Model untuk Matakuliah
 */
public class Matakuliah {
    private String kodeMK;
    private String namaMK;
    private int sks;
    private int semester;
    private String kodeProdi;
    private Date createdAt;

    // Constructor
    public Matakuliah() {
    }

    public Matakuliah(String kodeMK, String namaMK, int sks, int semester, String kodeProdi) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
        this.sks = sks;
        this.semester = semester;
        this.kodeProdi = kodeProdi;
    }

    public Matakuliah(String kodeMK, String namaMK, int sks, int semester, String kodeProdi, Date createdAt) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
        this.sks = sks;
        this.semester = semester;
        this.kodeProdi = kodeProdi;
        this.createdAt = createdAt;
    }

    // Getters dan Setters
    public String getKodeMK() {
        return kodeMK;
    }

    public void setKodeMK(String kodeMK) {
        this.kodeMK = kodeMK;
    }

    public String getNamaMK() {
        return namaMK;
    }

    public void setNamaMK(String namaMK) {
        this.namaMK = namaMK;
    }

    public int getSks() {
        return sks;
    }

    public void setSks(int sks) {
        this.sks = sks;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getKodeProdi() {
        return kodeProdi;
    }

    public void setKodeProdi(String kodeProdi) {
        this.kodeProdi = kodeProdi;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Matakuliah{" +
                "kodeMK='" + kodeMK + '\'' +
                ", namaMK='" + namaMK + '\'' +
                ", sks=" + sks +
                ", semester=" + semester +
                '}';
    }
}
