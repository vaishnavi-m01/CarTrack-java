package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.NewsTypeEntity;

public interface NewsTypeService {
    NewsTypeEntity save(NewsTypeEntity newsType);

    List<NewsTypeEntity> getAll();

    Optional<NewsTypeEntity> getById(Integer id);

    NewsTypeEntity update(Integer id, NewsTypeEntity newsType);

    void delete(Integer id);
}
