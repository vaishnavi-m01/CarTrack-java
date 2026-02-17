package com.cartrack.CarTrackPro.model;

import java.math.BigDecimal;
import com.cartrack.CarTrackPro.enums.InventoryStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MarketInventoryRequest {
    private Integer userId;
    private String vehicleName;
    private Integer vehicleTypeId;
    private Integer fuelTypeId;
    private Integer modelId;
    private Integer year;
    private BigDecimal priceNumeric;
    private String emiDisplay;
    private String imageUrl;
    private InventoryStatus status;
    private Integer categoryId;
    private String engineType;
    private Integer engineCc;
    private Integer powerHp;
    private Integer torqueNm;
    private String transmissionType;
    private Integer topSpeedKmh;
    private Object specifications; // JSON object
}
