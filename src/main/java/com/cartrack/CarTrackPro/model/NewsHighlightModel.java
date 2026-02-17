package com.cartrack.CarTrackPro.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "NewsHighlightModel", description = "Model for creating or updating news highlights")
public class NewsHighlightModel {
    private Integer id;
    private Integer typeId;
    private String badgeText;
    private String title;
    private String source;
    private String descriptionShort;
    private String contentFull;
    private Boolean isTrending;
}
