package com.cartrack.CarTrackPro.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "users")
@JsonPropertyOrder({ "id", "username", "email", "password", "profilePicUrl", "activeStatus", "roleId", "createdAt",
        "updatedAt" })
@EntityListeners(AuditingEntityListener.class)

public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String username;

    @Column(nullable = false, length = 100, unique = true)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "profile_pic_url")
    private String profilePicUrl;

    public String getProfilePicUrl() {
        if (profilePicUrl == null || profilePicUrl.isEmpty() || profilePicUrl.startsWith("http")) {
            return profilePicUrl;
        }
        try {
            return org.springframework.web.servlet.support.ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/uploads/")
                    .path(profilePicUrl)
                    .toUriString();
        } catch (Exception e) {
            return profilePicUrl;
        }
    }

    @Column(name = "active_status")
    private Boolean activeStatus = true;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id", nullable = false)
    private RoleEntity role;

    @CreatedDate
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @JsonProperty("roleId")
    public Integer getRoleId() {
        return role != null ? role.getId() : null;
    }

}
