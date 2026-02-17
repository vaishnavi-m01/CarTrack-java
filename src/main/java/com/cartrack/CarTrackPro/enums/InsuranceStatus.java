package com.cartrack.CarTrackPro.enums;

public enum InsuranceStatus {
    ACTIVE("ACTIVE"),
    EXPIRED("EXPIRED"),
    RENEWED("RENEWED");

    private final String value;

    InsuranceStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static InsuranceStatus fromValue(String value) {
        for (InsuranceStatus status : InsuranceStatus.values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown insurance status: " + value);
    }
}
