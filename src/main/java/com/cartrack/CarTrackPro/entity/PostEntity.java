package com.cartrack.CarTrackPro.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "post")
@JsonPropertyOrder({ "id", "content", "location", "feeling", "allowComments", "isPublic", "createdAt", "updatedAt",
        "media", "userId", "vehicleId" })
@EntityListeners(AuditingEntityListener.class)
public class PostEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, insertable = false, updatable = false)
    @JsonIgnore
    private UserEntity user;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "content", nullable = false, columnDefinition = "text")
    private String content;

    @Column(name = "location", length = 455)
    private String location;

    @Column(name = "feeling", length = 50)
    private String feeling;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "garage_vehicle_id")
    @JsonIgnore
    private VehicleEntity vehicle;

    @Column(name = "allow_comments")
    private Boolean allowComments = true;

    @Column(name = "is_public")
    private Boolean isPublic = true;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private java.util.List<PostMediaEntity> media;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime updatedAt;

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
