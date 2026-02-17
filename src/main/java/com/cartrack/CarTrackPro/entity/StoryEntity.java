package com.cartrack.CarTrackPro.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.cartrack.CarTrackPro.enums.PostMediaType;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "story")
@EntityListeners(AuditingEntityListener.class)
@JsonPropertyOrder({ "id", "mediaUrl", "mediaType", "caption", "captionMetadata", "createdAt", "updatedAt", "expiresAt",
        "userId" })
public class StoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, insertable = false, updatable = false)
    @JsonIgnore
    private UserEntity user;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "media_url", length = 500)
    private String mediaUrl;

    public String getMediaUrl() {
        if (mediaUrl == null || mediaUrl.isEmpty() || mediaUrl.startsWith("http")) {
            return mediaUrl;
        }
        try {
            return org.springframework.web.servlet.support.ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/uploads/")
                    .path(mediaUrl)
                    .toUriString();
        } catch (Exception e) {
            return mediaUrl;
        }
    }

    @Column(name = "media_type", nullable = false)
    private PostMediaType mediaType;

    @Column(name = "caption", columnDefinition = "text")
    private String caption;

    @Column(name = "caption_metadata", columnDefinition = "json")
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.JSON)
    private java.util.Map<String, Object> captionMetadata;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime updatedAt;

    @Column(name = "expires_at")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime expiresAt;

    @PrePersist
    public void prePersist() {
        if (this.expiresAt == null) {
            this.expiresAt = LocalDateTime.now().plusHours(24);
        }
    }

}
