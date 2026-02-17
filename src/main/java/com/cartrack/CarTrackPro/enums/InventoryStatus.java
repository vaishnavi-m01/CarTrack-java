package com.cartrack.CarTrackPro.enums;

public enum InventoryStatus {
    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE"),
    SOLD_OUT("SOLD_OUT"),
    DRAFT("DRAFT");

    private final String value;

    InventoryStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static InventoryStatus fromValue(String value) {
        for (InventoryStatus status : InventoryStatus.values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + value);
    }
}
