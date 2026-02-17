package com.cartrack.CarTrackPro.enums;

import lombok.Getter;

@Getter
public enum VehicleStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    SERVICE_DUE("Service Due");

    private final String value;

    VehicleStatus(String value) {
        this.value = value;
    }

    public static VehicleStatus fromValue(String value) {
        for (VehicleStatus status : VehicleStatus.values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + value);
    }
}
