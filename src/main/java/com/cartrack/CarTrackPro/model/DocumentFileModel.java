package com.cartrack.CarTrackPro.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@Schema(name = "DocumentFileModel", description = "Model for creating document files")
public class DocumentFileModel {
    private Integer id;
    private Integer documentId;
    private String fileUrl;

    @com.fasterxml.jackson.annotation.JsonIgnore
    private MultipartFile file;
}
