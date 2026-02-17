package com.cartrack.CarTrackPro.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.cartrack.CarTrackPro.enums.InventoryStatus;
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
@Table(name = "market_inventory")
@JsonPropertyOrder({
        "id", "userId", "vehicleName", "vehicleType", "model", "fuelType", "year",
        "priceNumeric", "emiDisplay", "imageUrl", "status", "colors", "category",
        "engineType", "engineCc", "powerHp", "torqueNm", "transmissionType",
        "topSpeedKmh", "specifications", "createdAt", "updatedAt"
})
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@EntityListeners(AuditingEntityListener.class)
public class MarketInventoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private UserEntity user;

    @Column(name = "vehicle_name", nullable = false, length = 150)
    private String vehicleName;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "vehicle_type_id", nullable = false)
    private VehicleTypeEntity vehicleType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "model_id", nullable = false)
    private ModelEntity model;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "fuel_type_id", nullable = false)
    private FuelTypeEntity fuelType;

    @Column(nullable = false)
    private Integer year;

    @Column(name = "price_numeric", precision = 10, scale = 2)
    private BigDecimal priceNumeric;

    @Column(name = "emi_display", length = 50)
    private String emiDisplay;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(nullable = false)
    private InventoryStatus status = InventoryStatus.ACTIVE;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @OneToMany(mappedBy = "marketInventory", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VehicleColorEntity> colors;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    private VehicleCategoriesEntity category;

    @Column(name = "engine_type", length = 50)
    private String engineType;

    @Column(name = "engine_cc")
    private Integer engineCc;

    @Column(name = "power_hp")
    private Integer powerHp;

    @Column(name = "torque_nm")
    private Integer torqueNm;

    @Column(name = "transmission_type", length = 50)
    private String transmissionType;

    @Column(name = "top_speed_kmh")
    private Integer topSpeedKmh;

    @Column(name = "specifications", columnDefinition = "json")
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.JSON)
    private String specifications;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Helper method for JSON serialization
    public Integer getUserId() {
        return user != null ? user.getId() : null;
    }
}
