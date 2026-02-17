package com.cartrack.CarTrackPro.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.cartrack.CarTrackPro.enums.PostMediaType;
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
@Table(name = "post_media")
@JsonPropertyOrder({ "id", "postId", "mediaUrl", "type", "aspectRatio", "createdAt", "updatedAt" })
@EntityListeners(AuditingEntityListener.class)
public class PostMediaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", nullable = false)
    @JsonIgnore
    private PostEntity post;

    @Column(name = "media_url", nullable = true, length = 500)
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

    @Column(name = "type", nullable = false)
    private PostMediaType type;

    @Column(name = "aspect_ratio", precision = 5, scale = 2)
    private BigDecimal aspectRatio;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime updatedAt;

    @JsonProperty("postId")
    public Integer getPostId() {
        return post != null ? post.getId() : null;
    }

    @JsonProperty("postId")
    public void setPostId(Integer postId) {
        if (postId != null && postId != 0) {
            this.post = new PostEntity();
            this.post.setId(postId);
        } else {
            this.post = null;
        }
    }
}
