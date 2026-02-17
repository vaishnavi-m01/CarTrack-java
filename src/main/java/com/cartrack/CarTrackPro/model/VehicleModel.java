package com.cartrack.CarTrackPro.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Getter
@Setter
@Schema(name = "VehicleModel", description = "Model for creating and updating vehicles")
@JsonIgnoreProperties(ignoreUnknown = true)
public class VehicleModel {

	private Integer id;
	private Integer userId;
	private Integer vehicleTypeId;
	private Integer brandId;
	private String customBrandName;
	private Integer modelId;
	private String customModelName;
	private String vehicleName;
	private Integer fuelTypeId;
	private Integer year;
	private String registration;
	private String transmission;
	private String engineCapacity;
	private String color;
	private BigDecimal purchasePrice;
	@com.fasterxml.jackson.annotation.JsonFormat(pattern = "yyyy-MM-dd")
	private java.time.LocalDate purchaseDate;
	@com.fasterxml.jackson.annotation.JsonFormat(pattern = "yyyy-MM-dd")
	private java.time.LocalDate insuranceExpiry;
	private Boolean isActive;
	private String imageUrl;
	private Double mileage;
	private Double fuelAvg;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
