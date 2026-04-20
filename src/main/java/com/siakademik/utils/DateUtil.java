package com.siakademik.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility untuk operasi tanggal
 */
public class DateUtil {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
    private static final SimpleDateFormat dateTimeFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
    private static final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

    /**
     * Konversi Date ke String format dd-MM-yyyy
     *
     * @param date Date yang akan dikonversi
     * @return String tanggal
     */
    public static String dateToString(Date date) {
        if (date == null) {
            return "";
        }
        return dateFormat.format(date);
    }

    /**
     * Konversi Date ke String format dd-MM-yyyy HH:mm:ss
     *
     * @param date Date yang akan dikonversi
     * @return String tanggal dan waktu
     */
    public static String dateTimeToString(Date date) {
        if (date == null) {
            return "";
        }
        return dateTimeFormat.format(date);
    }

    /**
     * Konversi Date ke String format HH:mm:ss
     *
     * @param date Date yang akan dikonversi
     * @return String waktu
     */
    public static String timeToString(Date date) {
        if (date == null) {
            return "";
        }
        return timeFormat.format(date);
    }

    /**
     * Konversi String ke Date
     *
     * @param dateString String tanggal format dd-MM-yyyy
     * @return Date object
     */
    public static Date stringToDate(String dateString) {
        try {
            return dateFormat.parse(dateString);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Get tanggal hari ini
     *
     * @return Date hari ini
     */
    public static Date today() {
        return new Date();
    }

    /**
     * Get tahun akademik saat ini
     * Contoh: "2025/2026" atau "2024/2025"
     *
     * @return Tahun akademik
     */
    public static String getCurrentAcademicYear() {
        Date now = new Date();
        SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy");
        int year = Integer.parseInt(yearFormat.format(now));

        // Jika bulan 1-7 (Januari-Juli), tahun akademik adalah tahun lalu sampai tahun sekarang
        // Jika bulan 8-12 (Agustus-Desember), tahun akademik adalah tahun sekarang sampai tahun depan
        SimpleDateFormat monthFormat = new SimpleDateFormat("MM");
        int month = Integer.parseInt(monthFormat.format(now));

        if (month >= 8) {
            return year + "/" + (year + 1);
        } else {
            return (year - 1) + "/" + year;
        }
    }
}

