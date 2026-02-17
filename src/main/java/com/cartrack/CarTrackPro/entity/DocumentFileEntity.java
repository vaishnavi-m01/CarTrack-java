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
@Table(name = "document_files")
@JsonPropertyOrder({
        "id", "documentId", "fileUrl", "createdAt", "updatedAt"
})
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@EntityListeners(AuditingEntityListener.class)
public class DocumentFileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "document_id", nullable = false)
    @JsonIgnore
    private DocumentEntity document;

    @Column(name = "file_url", nullable = false, length = 500)
    private String fileUrl;

    public String getFileUrl() {
        if (fileUrl == null || fileUrl.isEmpty() || fileUrl.startsWith("http")) {
            return fileUrl;
        }
        try {
            return org.springframework.web.servlet.support.ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/uploads/")
                    .path(fileUrl)
                    .toUriString();
        } catch (Exception e) {
            return fileUrl;
        }
    }

    @JsonIgnore
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @JsonIgnore
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Helper methods for JSON
    @JsonProperty("documentId")
    public Integer getDocumentId() {
        return document != null ? document.getId() : null;
    }

    @JsonProperty("documentId")
    public void setDocumentId(Integer documentId) {
        if (documentId != null && documentId != 0) {
            this.document = new DocumentEntity();
            this.document.setId(documentId);
        } else {
            this.document = null;
        }
    }
}
