package com.siakademik.enums;

/**
 * Enum untuk status mahasiswa
 */
public enum StatusEnum {
    AKTIF("AKTIF", "Aktif"),
    NONAKTIF("NONAKTIF", "Non-Aktif");

    private final String value;
    private final String display;

    StatusEnum(String value, String display) {
        this.value = value;
        this.display = display;
    }

    public String getValue() {
        return value;
    }

    public String getDisplay() {
        return display;
    }

    public static StatusEnum fromValue(String value) {
        for (StatusEnum status : StatusEnum.values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + value);
    }

    @Override
    public String toString() {
        return display;
    }
}

