package org.example.entity;

public enum RiderStatus {
    ONLINE,
    OFFLINE,
    BUSY;

    public static RiderStatus fromDbValue(String value) {
        if (value == null || value.isBlank()) {
            return OFFLINE;
        }
        return RiderStatus.valueOf(value.trim().toUpperCase());
    }

    public String toDbValue() {
        return name().toLowerCase();
    }
}
