package com.cartrack.CarTrackPro.model;

import com.cartrack.CarTrackPro.entity.ImageType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@Schema(name = "VehicleColorImageModel", description = "Model for creating or updating vehicle color images")
public class VehicleColorImageModel {
    private Integer id;
    private Integer vehicleColorId;
    private String imageUrl;
    private ImageType imageType;
    private Boolean isPrimary;
    private Integer sortOrder;
    private Boolean activeStatus;

    @com.fasterxml.jackson.annotation.JsonIgnore
    private MultipartFile file;
}
