package com.cartrack.CarTrackPro.converter;

import com.cartrack.CarTrackPro.enums.PostMediaType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PostMediaTypeConverter implements AttributeConverter<PostMediaType, String> {

    @Override
    public String convertToDatabaseColumn(PostMediaType attribute) {
        return attribute != null ? attribute.getValue() : null;
    }

    @Override
    public PostMediaType convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return PostMediaType.fromValue(dbData);
    }
}
