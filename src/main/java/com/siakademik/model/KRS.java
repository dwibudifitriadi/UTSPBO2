package com.siakademik.model;

import java.util.Date;

/**
 * Model untuk KRS (Kartu Rencana Studi)
 */
public class KRS {
    private int id;
    private String nim;
    private String kodeMK;
    private int pengampuId;
    private int semester;
    private String tahunAkademik;
    private boolean isMengulang;
    private boolean uktLunas;
    private boolean accDosenWali;
    private boolean accDosenProdi;
    private Date accAt;
    private Integer createdBy;
    private Date createdAt;

    // Constructor
    public KRS() {
    }

    public KRS(String nim, String kodeMK, int pengampuId, int semester, String tahunAkademik) {
        this.nim = nim;
        this.kodeMK = kodeMK;
        this.pengampuId = pengampuId;
        this.semester = semester;
        this.tahunAkademik = tahunAkademik;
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

    public boolean isMengulang() {
        return isMengulang;
    }

    public void setMengulang(boolean mengulang) {
        isMengulang = mengulang;
    }

    public boolean isUktLunas() {
        return uktLunas;
    }

    public void setUktLunas(boolean uktLunas) {
        this.uktLunas = uktLunas;
    }

    public boolean isAccDosenWali() {
        return accDosenWali;
    }

    public void setAccDosenWali(boolean accDosenWali) {
        this.accDosenWali = accDosenWali;
    }

    public boolean isAccDosenProdi() {
        return accDosenProdi;
    }

    public void setAccDosenProdi(boolean accDosenProdi) {
        this.accDosenProdi = accDosenProdi;
    }

    public Date getAccAt() {
        return accAt;
    }

    public void setAccAt(Date accAt) {
        this.accAt = accAt;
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

    @Override
    public String toString() {
        return "KRS{" +
                "id=" + id +
                ", nim='" + nim + '\'' +
                ", kodeMK='" + kodeMK + '\'' +
                '}';
    }
}

