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
@Table(name = "news_highlights")
@EntityListeners(AuditingEntityListener.class)
@JsonPropertyOrder({ "id", "typeId", "title", "badgeText", "source", "descriptionShort", "contentFull", "imageUrl",
        "isTrending",
        "createdAt", "updatedAt" })
public class NewsHighlightEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id", nullable = false)
    @JsonIgnore
    private NewsTypeEntity newsType;

    @Column(name = "badge_text", length = 50)
    private String badgeText;

    @Column(nullable = false)
    private String title;

    @Column(length = 100)
    private String source;

    @Column(name = "description_short", columnDefinition = "text")
    private String descriptionShort;

    @Column(name = "content_full", columnDefinition = "text")
    private String contentFull;

    @Column(name = "image_url", length = 500)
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

    @Column(name = "is_trending")
    private Boolean isTrending = false;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @LastModifiedDate
    @Column(name = "updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    @JsonProperty("typeId")
    public Integer getTypeId() {
        return newsType != null ? newsType.getId() : null;
    }

    @JsonProperty("typeId")
    public void setTypeId(Integer typeId) {
        if (typeId != null && typeId != 0) {
            this.newsType = new NewsTypeEntity();
            this.newsType.setId(typeId);
        } else {
            this.newsType = null;
        }
    }
}
