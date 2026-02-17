package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cartrack.CarTrackPro.entity.NewsHighlightEntity;
import com.cartrack.CarTrackPro.entity.NewsTypeEntity;
import com.cartrack.CarTrackPro.repository.NewsHighlightRepository;
import com.cartrack.CarTrackPro.service.NewsHighlightService;

@Service
@Transactional
public class NewsHighlightServiceImpl implements NewsHighlightService {

    @Autowired
    private NewsHighlightRepository newsHighlightRepository;

    @Autowired
    private com.cartrack.CarTrackPro.service.FileStorageService fileStorageService;

    @Override
    public NewsHighlightEntity save(com.cartrack.CarTrackPro.model.NewsHighlightModel model) {
        NewsHighlightEntity newsHighlight = new NewsHighlightEntity();
        mapModelToEntity(model, newsHighlight);
        return newsHighlightRepository.save(newsHighlight);
    }

    private void mapModelToEntity(com.cartrack.CarTrackPro.model.NewsHighlightModel model, NewsHighlightEntity entity) {
        if (model.getTitle() != null)
            entity.setTitle(model.getTitle());
        if (model.getBadgeText() != null)
            entity.setBadgeText(model.getBadgeText());
        if (model.getSource() != null)
            entity.setSource(model.getSource());
        if (model.getDescriptionShort() != null)
            entity.setDescriptionShort(model.getDescriptionShort());
        if (model.getContentFull() != null)
            entity.setContentFull(model.getContentFull());
        if (model.getIsTrending() != null)
            entity.setIsTrending(model.getIsTrending());

        if (model.getTypeId() != null) {
            NewsTypeEntity type = new NewsTypeEntity();
            type.setId(model.getTypeId());
            entity.setNewsType(type);
        }
    }

    @Override
    public List<NewsHighlightEntity> getAll() {
        return newsHighlightRepository.findAll();
    }

    @Override
    public Optional<NewsHighlightEntity> getById(Integer id) {
        return newsHighlightRepository.findById(id);
    }

    @Override
    public List<NewsHighlightEntity> getTrending() {
        return newsHighlightRepository.findByIsTrendingTrue();
    }

    @Override
    public List<NewsHighlightEntity> getByTypeId(Integer typeId) {
        return newsHighlightRepository.findByNewsType_Id(typeId);
    }

    @Override
    public NewsHighlightEntity update(Integer id, com.cartrack.CarTrackPro.model.NewsHighlightModel model) {
        return newsHighlightRepository.findById(id).map(existing -> {
            mapModelToEntity(model, existing);
            return newsHighlightRepository.save(existing);
        }).orElse(null);
    }

    @Override
    public NewsHighlightEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file) {
        return newsHighlightRepository.findById(id).map(existing -> {
            if (file != null && !file.isEmpty()) {
                // Cleanup old file
                fileStorageService.deleteFile(existing.getImageUrl());

                String fileName = fileStorageService.storeFile(file);
                existing.setImageUrl(fileName);
                return newsHighlightRepository.save(existing);
            }
            throw new RuntimeException("File is empty or null");
        }).orElseThrow(() -> new RuntimeException("NewsHighlight not found with id: " + id));
    }

    @Override
    public void delete(Integer id) {
        newsHighlightRepository.deleteById(id);
    }
}
