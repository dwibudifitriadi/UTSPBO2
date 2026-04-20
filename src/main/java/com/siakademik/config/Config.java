package com.siakademik.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Konfigurasi database dari file db.properties
 */
public class Config {
    private static Properties properties = new Properties();

    static {
        try {
            String path = "src/main/resources/db.properties";
            FileInputStream fis = new FileInputStream(path);
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            System.err.println("Error loading db.properties: " + e.getMessage());
        }
    }

    public static String getDBDriver() {
        return properties.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");
    }

    public static String getDBUrl() {
        return properties.getProperty("db.url", "jdbc:mysql://localhost:3306/uts_pbo2");
    }

    public static String getDBUser() {
        return properties.getProperty("db.user", "root");
    }

    public static String getDBPassword() {
        return properties.getProperty("db.password", "");
    }
}

