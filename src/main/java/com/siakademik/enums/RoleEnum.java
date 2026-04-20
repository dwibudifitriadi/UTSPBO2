package com.siakademik.enums;

/**
 * Enum untuk role pengguna
 */
public enum RoleEnum {
    ADMIN("ADMIN", "Administrator"),
    OPERATOR("OPERATOR", "Operator Akademik");

    private final String value;
    private final String display;

    RoleEnum(String value, String display) {
        this.value = value;
        this.display = display;
    }

    public String getValue() {
        return value;
    }

    public String getDisplay() {
        return display;
    }

    public static RoleEnum fromValue(String value) {
        for (RoleEnum role : RoleEnum.values()) {
            if (role.value.equals(value)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Unknown role: " + value);
    }

    @Override
    public String toString() {
        return display;
    }
}

