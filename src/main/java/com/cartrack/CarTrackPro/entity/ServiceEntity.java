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
@Table(name = "services")
@JsonPropertyOrder({
        "id", "vehicleId", "serviceTitle", "odometer", "serviceCenter",
        "amount", "date", "note", "createdAt", "updatedAt"
})
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@EntityListeners(AuditingEntityListener.class)
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    @JsonIgnore
    private VehicleEntity vehicle;

    @Column(name = "service_title", nullable = false, length = 100)
    private String serviceTitle;

    @Column(nullable = false)
    private Integer odometer;

    @Column(name = "service_center", length = 100)
    private String serviceCenter;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate date;

    @Column(name = "note", columnDefinition = "text")
    private String note;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Helper methods for JSON
    @JsonProperty("vehicleId")
    public Integer getVehicleId() {
        return vehicle != null ? vehicle.getId() : null;
    }

    @JsonProperty("vehicleId")
    public void setVehicleId(Integer vehicleId) {
        if (vehicleId != null && vehicleId != 0) {
            this.vehicle = new VehicleEntity();
            this.vehicle.setId(vehicleId);
        } else {
            this.vehicle = null;
        }
    }
}
