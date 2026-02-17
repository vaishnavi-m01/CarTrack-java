package com.cartrack.CarTrackPro.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "vehicles")
@JsonPropertyOrder({
        "id", "userId", "vehicleTypeId", "brandId", "customBrandName", "modelId", "customModelName", "vehicleName",
        "fuelTypeId", "year", "registration", "transmission", "engineCapacity", "color",
        "purchaseDate", "purchasePrice", "insuranceExpiry", "totalTrips", "totalRefuels", "imageUrl", "isActive", "createdAt", "updatedAt"
})
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@EntityListeners(AuditingEntityListener.class)
public class VehicleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, insertable = false, updatable = false)
    @JsonIgnore
    private UserEntity user;

    @Column(name = "user_id")
    private Integer userId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "vehicle_type_id", nullable = false)
    @JsonIgnore
    private VehicleTypeEntity vehicleType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "brand_id")
    @JsonIgnore
    private BrandEntity brand;

    @Column(name = "custom_brand_name", length = 100, columnDefinition = "varchar(100)")
    private String customBrandName;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "model_id")
    @JsonIgnore
    private ModelEntity model;

    @Column(name = "custom_model_name", length = 100, columnDefinition = "varchar(100)")
    private String customModelName;

    @Column(name = "vehicle_name", length = 100, columnDefinition = "varchar(100)")
    private String vehicleName;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "fuel_type_id", nullable = false)
    @JsonIgnore
    private FuelTypeEntity fuelType;

    @Column(nullable = false)
    private Integer year;

    @Column(nullable = false, unique = true, length = 20, columnDefinition = "varchar(20)")
    private String registration;

    @Convert(converter = TransmissionConverter.class)
    @Column(nullable = false, length = 255, columnDefinition = "varchar(255)")
    private Transmission transmission;

    @Column(name = "engine_capacity", length = 20, columnDefinition = "varchar(20)")
    private String engineCapacity;

    @Column(length = 30, columnDefinition = "varchar(30)")
    private String color;

    @Column(name = "purchase_date")
    private LocalDate purchaseDate;

    @Column(name = "purchase_price", precision = 10, scale = 2)
    private BigDecimal purchasePrice;

    @Column(name = "insurance_expiry")
    private LocalDate insuranceExpiry;

    @org.hibernate.annotations.Formula("(SELECT COUNT(t.id) FROM trips t WHERE t.vehicle_id = id)")
    private Integer totalTrips;

    @org.hibernate.annotations.Formula("(SELECT COUNT(f.id) FROM fuel_logs f WHERE f.vehicle_id = id)")
    private Integer totalRefuels;

    @Column(name = "image_url", length = 255)
    private String imageUrl;

    @Column(name = "mileage")
    private Double mileage;

    @Column(name = "fuel_avg")
    private Double fuelAvg;

    public String getImageUrl() {
        if (imageUrl == null || imageUrl.isEmpty() || imageUrl.startsWith("http")) {
            return imageUrl;
        }
        try {
            return org.springframework.web.servlet.support.ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/uploads/")
                    .path(imageUrl)
                    .toUriString();
        } catch (Exception e) {
            return imageUrl;
        }
    }

    @Column(name = "is_active", nullable = false, columnDefinition = "tinyint(1) default 1")
    private Boolean isActive = true;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @JsonProperty("vehicleTypeId")
    public Integer getVehicleTypeId() {
        return vehicleType != null ? vehicleType.getId() : null;
    }

    @JsonProperty("vehicleTypeId")
    public void setVehicleTypeId(Integer id) {
        if (id != null && id != 0) {
            this.vehicleType = new VehicleTypeEntity();
            this.vehicleType.setId(id);
        } else {
            this.vehicleType = null;
        }
    }

    @JsonProperty("brandId")
    public Integer getBrandId() {
        return brand != null ? brand.getId() : null;
    }

    @JsonProperty("brandId")
    public void setBrandId(Integer id) {
        if (id != null && id != 0) {
            this.brand = new BrandEntity();
            this.brand.setId(id);
        } else {
            this.brand = null;
        }
    }

    @JsonProperty("modelId")
    public Integer getModelId() {
        return model != null ? model.getId() : null;
    }

    @JsonProperty("modelId")
    public void setModelId(Integer id) {
        if (id != null && id != 0) {
            this.model = new ModelEntity();
            this.model.setId(id);
        } else {
            this.model = null;
        }
    }

    @JsonProperty("fuelTypeId")
    public Integer getFuelTypeId() {
        return fuelType != null ? fuelType.getId() : null;
    }

    @JsonProperty("fuelTypeId")
    public void setFuelTypeId(Integer id) {
        if (id != null && id != 0) {
            this.fuelType = new FuelTypeEntity();
            this.fuelType.setId(id);
        } else {
            this.fuelType = null;
        }
    }
}
