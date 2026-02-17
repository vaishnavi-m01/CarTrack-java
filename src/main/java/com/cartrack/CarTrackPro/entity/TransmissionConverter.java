package com.cartrack.CarTrackPro.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class TransmissionConverter implements AttributeConverter<Transmission, String> {

    @Override
    public String convertToDatabaseColumn(Transmission attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getValue();
    }

    @Override
    public Transmission convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        try {
            return Transmission.fromValue(dbData);
        } catch (IllegalArgumentException e) {
            // Fallback to name-based lookup if value-based fails
            try {
                return Transmission.valueOf(dbData.toUpperCase());
            } catch (Exception ex) {
                return null;
            }
        }
    }
}
