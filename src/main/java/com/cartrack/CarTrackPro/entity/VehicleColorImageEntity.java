package com.cartrack.CarTrackPro.entity;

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
@Table(name = "vehicle_color_images")
@JsonPropertyOrder({ "id", "vehicleColorId", "imageUrl", "imageType", "isPrimary", "sortOrder", "activeStatus",
        "createdAt", "updatedAt" })
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@EntityListeners(AuditingEntityListener.class)
public class VehicleColorImageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_color_id", nullable = false)
    @JsonIgnore
    private VehicleColorEntity vehicleColor;

    @Column(name = "image_url", nullable = false, length = 500)
    private String imageUrl;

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

    @Enumerated(EnumType.STRING)
    @Column(name = "image_type")
    private ImageType imageType = ImageType.OTHER;

    @Column(name = "is_primary")
    private Boolean isPrimary = false;

    @Column(name = "sort_order")
    private Integer sortOrder = 0;

    @Column(name = "active_status")
    private Boolean activeStatus = true;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Helper method to get vehicleColorId for JSON serialization
    @JsonProperty("vehicleColorId")
    public Integer getVehicleColorId() {
        return vehicleColor != null ? vehicleColor.getId() : null;
    }

    @JsonProperty("vehicleColorId")
    public void setVehicleColorId(Integer vehicleColorId) {
        if (vehicleColorId != null) {
            this.vehicleColor = new VehicleColorEntity();
            this.vehicleColor.setId(vehicleColorId);
        }
    }
}
