package com.cartrack.CarTrackPro.entity;

import lombok.Getter;

@Getter
public enum Transmission {
    MANUAL("Manual"),
    AUTOMATIC("Automatic");

    private final String value;

    Transmission(String value) {
        this.value = value;
    }

    public static Transmission fromValue(String value) {
        for (Transmission t : Transmission.values()) {
            if (t.value.equalsIgnoreCase(value)) {
                return t;
            }
        }
        throw new IllegalArgumentException("Unknown transmission: " + value);
    }
}
