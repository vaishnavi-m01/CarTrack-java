package com.cartrack.CarTrackPro.entity;

import com.cartrack.CarTrackPro.enums.VehicleStatus;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class VehicleStatusConverter implements AttributeConverter<VehicleStatus, String> {

    @Override
    public String convertToDatabaseColumn(VehicleStatus attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getValue();
    }

    @Override
    public VehicleStatus convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return VehicleStatus.fromValue(dbData);
    }
}
