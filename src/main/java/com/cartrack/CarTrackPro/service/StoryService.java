package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.StoryEntity;
import com.cartrack.CarTrackPro.model.StoryModel;

public interface StoryService {
    StoryEntity create(StoryModel model);

    StoryEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file);

    List<StoryEntity> getAll(Integer userId);

    List<StoryEntity> getActiveStories();

    Optional<StoryEntity> getById(Integer id);

    StoryEntity update(Integer id, StoryModel model);

    void delete(Integer id);

    void cleanupExpiredStories();
}
