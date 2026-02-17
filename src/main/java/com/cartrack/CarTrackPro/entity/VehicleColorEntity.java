package com.cartrack.CarTrackPro.entity;

import java.time.LocalDateTime;
import java.util.List;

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
@Table(name = "vehicle_colors")
@JsonPropertyOrder({ "id", "marketInventoryId", "colorName", "activeStatus", "images", "createdAt", "updatedAt" })
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@EntityListeners(AuditingEntityListener.class)
public class VehicleColorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "market_inventory_id", nullable = false)
    @JsonIgnore
    private MarketInventoryEntity marketInventory;

    @Column(name = "color_name", nullable = false, length = 50)
    private String colorName;

    @Column(name = "active_status")
    private Boolean activeStatus = true;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @OneToMany(mappedBy = "vehicleColor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VehicleColorImageEntity> images;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Helper method for JSON serialization
    @JsonProperty("marketInventoryId")
    public Integer getMarketInventoryId() {
        return marketInventory != null ? marketInventory.getId() : null;
    }

    @JsonProperty("marketInventoryId")
    public void setMarketInventoryId(Integer marketInventoryId) {
        if (marketInventoryId != null) {
            this.marketInventory = new MarketInventoryEntity();
            this.marketInventory.setId(marketInventoryId);
        }
    }
}
