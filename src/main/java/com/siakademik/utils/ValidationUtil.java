package com.siakademik.utils;

/**
 * Utility untuk validasi input
 */
public class ValidationUtil {

    /**
     * Validasi NIM (harus 5 digit)
     *
     * @param nim NIM yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidNIM(String nim) {
        return nim != null && nim.matches("^[0-9]{5}$");
    }

    /**
     * Validasi kode dosen (format DSN + 3 digit)
     *
     * @param kodeDosen Kode dosen yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidKodeDosen(String kodeDosen) {
        return kodeDosen != null && kodeDosen.matches("^DSN[0-9]{3}$");
    }

    /**
     * Validasi email
     *
     * @param email Email yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    /**
     * Validasi username (minimal 4 karakter, maksimal 40)
     *
     * @param username Username yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidUsername(String username) {
        return username != null && username.length() >= 4 && username.length() <= 40;
    }

    /**
     * Validasi password (minimal 6 karakter)
     *
     * @param password Password yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    /**
     * Validasi nama (tidak boleh kosong dan tidak boleh hanya spasi)
     *
     * @param nama Nama yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidNama(String nama) {
        return nama != null && !nama.trim().isEmpty();
    }

    /**
     * Validasi SKS (1-6)
     *
     * @param sks SKS yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidSKS(int sks) {
        return sks >= 1 && sks <= 6;
    }

    /**
     * Validasi semester (1-8)
     *
     * @param semester Semester yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidSemester(int semester) {
        return semester >= 1 && semester <= 8;
    }

    /**
     * Validasi nilai (0-100)
     *
     * @param nilai Nilai yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidNilai(double nilai) {
        return nilai >= 0 && nilai <= 100;
    }

    /**
     * Validasi bobot penilaian (0-100)
     *
     * @param bobot Bobot yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidBobot(double bobot) {
        return bobot >= 0 && bobot <= 100;
    }

    /**
     * Validasi total bobot (harus 100)
     *
     * @param bobotAbsensi Bobot absensi
     * @param bobotTugas Bobot tugas
     * @param bobotKuis Bobot kuis
     * @param bobotUTS Bobot UTS
     * @param bobotUAS Bobot UAS
     * @return true jika total = 100
     */
    public static boolean isValidTotalBobot(double bobotAbsensi, double bobotTugas,
                                            double bobotKuis, double bobotUTS, double bobotUAS) {
        double total = bobotAbsensi + bobotTugas + bobotKuis + bobotUTS + bobotUAS;
        return Math.abs(total - 100.0) < 0.01;
    }

    /**
     * Validasi bobot komponen penilaian pengampu.
     * Semua komponen harus di rentang 0-100 dan total wajib 100.
     */
    public static boolean isValidKomposisiBobotPengampu(double bobotAbsensi, double bobotTugas,
                                                        double bobotKuis, double bobotUTS, double bobotUAS) {
        return isValidBobot(bobotAbsensi)
                && isValidBobot(bobotTugas)
                && isValidBobot(bobotKuis)
                && isValidBobot(bobotUTS)
                && isValidBobot(bobotUAS)
                && isValidTotalBobot(bobotAbsensi, bobotTugas, bobotKuis, bobotUTS, bobotUAS);
    }

    /**
     * Validasi field tidak boleh kosong
     *
     * @param value Nilai yang akan divalidasi
     * @return true jika tidak kosong
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validasi tahun akademik (format yyyy/yyyy)
     *
     * @param tahunAkademik Tahun akademik yang akan divalidasi
     * @return true jika valid
     */
    public static boolean isValidTahunAkademik(String tahunAkademik) {
        return tahunAkademik != null && tahunAkademik.matches("^[0-9]{4}/[0-9]{4}$");
    }
}

