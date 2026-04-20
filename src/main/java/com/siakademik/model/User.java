package com.siakademik.model;

import java.util.Date;

/**
 * Model untuk User
 */
public class User {
    private int id;
    private String username;
    private String passwordHash;
    private String role; // ADMIN, OPERATOR
    private String namaLengkap;
    private Date createdAt;

    // Constructor
    public User() {
    }

    public User(String username, String passwordHash, String role, String namaLengkap) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.namaLengkap = namaLengkap;
    }

    public User(int id, String username, String passwordHash, String role, String namaLengkap, Date createdAt) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.namaLengkap = namaLengkap;
        this.createdAt = createdAt;
    }

    // Getters dan Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                ", namaLengkap='" + namaLengkap + '\'' +
                '}';
    }
}

