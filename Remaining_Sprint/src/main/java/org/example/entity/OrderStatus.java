package org.example.entity;

public enum OrderStatus {
    PLACED,
    CONFIRMED,
    PREPARING,
    OUT_FOR_DELIVERY,
    DELIVERED,
    CANCELLED;

    public static OrderStatus fromDbValue(String value) {
        if (value == null || value.isBlank()) {
            return PLACED;
        }
        return OrderStatus.valueOf(value.trim().toUpperCase());
    }

    public String toDbValue() {
        return name().toLowerCase();
    }
}
