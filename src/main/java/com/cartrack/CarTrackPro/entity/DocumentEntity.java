package com.cartrack.CarTrackPro.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "documents")
@JsonPropertyOrder({
        "id", "vehicleId", "documentTypetypeId", "documentType", "title", "files", "expiryDate", "addedDate",
        "createdAt",
        "updatedAt"
})
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@EntityListeners(AuditingEntityListener.class)
public class DocumentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    @JsonIgnore
    private VehicleEntity vehicle;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "type_id", nullable = false)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private DocumentTypeEntity documentType;

    @Column(nullable = false, length = 255)
    private String title;

    @OneToMany(mappedBy = "document", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private java.util.List<DocumentFileEntity> files = new java.util.ArrayList<>();

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "added_date", nullable = false)
    private LocalDate addedDate;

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

    @JsonProperty("documentTypetypeId")
    public Integer getTypeId() {
        return documentType != null ? documentType.getId() : null;
    }

    @JsonProperty("documentTypetypeId")
    public void setTypeId(Integer typeId) {
        if (typeId != null && typeId != 0) {
            this.documentType = new DocumentTypeEntity();
            this.documentType.setId(typeId);
        } else {
            this.documentType = null;
        }
    }
}
