package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.NewsHighlightEntity;
import com.cartrack.CarTrackPro.model.NewsHighlightModel;

public interface NewsHighlightService {
    NewsHighlightEntity save(NewsHighlightModel newsHighlight);

    NewsHighlightEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file);

    List<NewsHighlightEntity> getAll();

    Optional<NewsHighlightEntity> getById(Integer id);

    List<NewsHighlightEntity> getTrending();

    List<NewsHighlightEntity> getByTypeId(Integer typeId);

    NewsHighlightEntity update(Integer id, NewsHighlightModel newsHighlight);

    void delete(Integer id);
}
