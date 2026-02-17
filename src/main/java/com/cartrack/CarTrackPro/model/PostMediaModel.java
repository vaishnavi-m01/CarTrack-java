package com.cartrack.CarTrackPro.model;

import com.cartrack.CarTrackPro.enums.PostMediaType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@Schema(name = "PostMediaModel", description = "Model for creating or updating post media")
public class PostMediaModel {
    private Integer id;
    private Integer postId;
    private String mediaUrl;
    private PostMediaType type;
    private BigDecimal aspectRatio;

    @com.fasterxml.jackson.annotation.JsonIgnore
    private MultipartFile file;
}
