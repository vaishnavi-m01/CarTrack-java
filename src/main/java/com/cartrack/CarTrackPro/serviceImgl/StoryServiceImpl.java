package com.cartrack.CarTrackPro.serviceImgl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cartrack.CarTrackPro.entity.StoryEntity;
import com.cartrack.CarTrackPro.model.StoryModel;
import com.cartrack.CarTrackPro.repository.StoryRepository;
import com.cartrack.CarTrackPro.service.StoryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class StoryServiceImpl implements StoryService {

    private final StoryRepository storyRepository;
    private final com.cartrack.CarTrackPro.service.FileStorageService fileStorageService;

    @Override
    public StoryEntity create(StoryModel model) {
        StoryEntity entity = new StoryEntity();
        mapModelToEntity(model, entity);
        entity.setId(null);
        // Set a default empty string to avoid "Column 'media_url' cannot be null" error
        // in two-step upload
        if (entity.getMediaUrl() == null) {
            entity.setMediaUrl("");
        }

        if (model.getFile() != null && !model.getFile().isEmpty()) {
            String fileName = fileStorageService.storeFile(model.getFile());
            entity.setMediaUrl(fileName);
        }
        return storyRepository.save(entity);
    }

    @Override
    public StoryEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file) {
        StoryEntity entity = getById(id)
                .orElseThrow(() -> new RuntimeException("Story not found with id: " + id));

        if (file != null && !file.isEmpty()) {
            // Cleanup old file
            fileStorageService.deleteFile(entity.getMediaUrl());

            String fileName = fileStorageService.storeFile(file);
            entity.setMediaUrl(fileName);
            return storyRepository.save(entity);
        }
        throw new RuntimeException("File is empty or null");
    }

    private void mapModelToEntity(StoryModel model, StoryEntity entity) {
        if (model.getMediaType() != null)
            entity.setMediaType(model.getMediaType());
        if (model.getCaption() != null)
            entity.setCaption(model.getCaption());
        if (model.getCaptionMetadata() != null)
            entity.setCaptionMetadata(model.getCaptionMetadata());
        if (model.getExpiresAt() != null)
            entity.setExpiresAt(model.getExpiresAt());

        if (model.getUserId() != null) {
            entity.setUserId(model.getUserId());
        }
    }

    @Override
    public List<StoryEntity> getAll(Integer userId) {
        if (userId != null && userId != 0) {
            return storyRepository.findByUserId(userId);
        }
        return storyRepository.findAll();
    }

    @Override
    public List<StoryEntity> getActiveStories() {
        return storyRepository.findByExpiresAtAfter(LocalDateTime.now());
    }

    @Override
    public Optional<StoryEntity> getById(Integer id) {
        return storyRepository.findById(id);
    }

    @Override
    public StoryEntity update(Integer id, StoryModel model) {
        StoryEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Story not found with id: " + id));

        mapModelToEntity(model, existing);

        if (model.getFile() != null && !model.getFile().isEmpty()) {
            String fileName = fileStorageService.storeFile(model.getFile());
            existing.setMediaUrl(fileName);
        }

        return storyRepository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        storyRepository.deleteById(id);
    }

    @Override
    @Transactional
    @Scheduled(cron = "0 0 * * * *") // Runs every hour
    public void cleanupExpiredStories() {
        log.info("Starting cleanup of expired stories...");
        storyRepository.deleteByExpiresAtBefore(LocalDateTime.now());
        log.info("Expired stories cleanup completed.");
    }
}
