package com.cartrack.CarTrackPro.entity;

public enum ImageType {
    FRONT("FRONT"),
    BACK("BACK"),
    SIDE("SIDE"),
    INTERIOR("INTERIOR"),
    ENGINE("ENGINE"),
    OTHER("OTHER");

    private final String value;

    ImageType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static ImageType fromValue(String value) {
        for (ImageType type : ImageType.values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown image type: " + value);
    }
}
