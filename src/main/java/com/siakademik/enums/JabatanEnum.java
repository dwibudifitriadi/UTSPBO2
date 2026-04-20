package com.siakademik.enums;

/**
 * Enum untuk jabatan dosen
 */
public enum JabatanEnum {
    DOSEN("DOSEN", "Dosen"),
    DOSEN_WALI("DOSEN_WALI", "Dosen Wali"),
    KAPRODI("KAPRODI", "Kepala Program Studi");

    private final String value;
    private final String display;

    JabatanEnum(String value, String display) {
        this.value = value;
        this.display = display;
    }

    public String getValue() {
        return value;
    }

    public String getDisplay() {
        return display;
    }

    public static JabatanEnum fromValue(String value) {
        for (JabatanEnum jabatan : JabatanEnum.values()) {
            if (jabatan.value.equals(value)) {
                return jabatan;
            }
        }
        throw new IllegalArgumentException("Unknown jabatan: " + value);
    }

    @Override
    public String toString() {
        return display;
    }
}

