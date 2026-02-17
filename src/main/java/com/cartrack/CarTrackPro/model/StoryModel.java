package com.cartrack.CarTrackPro.model;

import com.cartrack.CarTrackPro.enums.PostMediaType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDateTime;

@Getter
@Setter
@Schema(name = "StoryModel", description = "Model for creating stories")
public class StoryModel {
    private Integer id;
    private Integer userId;
    private PostMediaType mediaType;
    private String caption;
    @Schema(example = "{}")
    private java.util.Map<String, Object> captionMetadata;
    private LocalDateTime expiresAt;

    @com.fasterxml.jackson.annotation.JsonIgnore
    private MultipartFile file;
}
