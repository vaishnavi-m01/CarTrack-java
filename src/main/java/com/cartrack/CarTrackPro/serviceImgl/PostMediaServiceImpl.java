package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.PostMediaEntity;
import com.cartrack.CarTrackPro.model.PostMediaModel;
import com.cartrack.CarTrackPro.repository.PostMediaRepository;
import com.cartrack.CarTrackPro.service.PostMediaService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostMediaServiceImpl implements PostMediaService {

    private final PostMediaRepository postMediaRepository;
    private final com.cartrack.CarTrackPro.service.FileStorageService fileStorageService;

    @Override
    public PostMediaEntity create(PostMediaModel model) {
        PostMediaEntity entity = new PostMediaEntity();
        mapModelToEntity(model, entity);
        entity.setId(null);

        if (model.getFile() != null && !model.getFile().isEmpty()) {
            String fileName = fileStorageService.storeFile(model.getFile());
            entity.setMediaUrl(fileName);
        }

        return postMediaRepository.save(entity);
    }

    private void mapModelToEntity(PostMediaModel model, PostMediaEntity entity) {
        if (model.getType() != null)
            entity.setType(model.getType());
        if (model.getAspectRatio() != null)
            entity.setAspectRatio(model.getAspectRatio());
        if (model.getMediaUrl() != null)
            entity.setMediaUrl(model.getMediaUrl());

        if (model.getPostId() != null) {
            com.cartrack.CarTrackPro.entity.PostEntity post = new com.cartrack.CarTrackPro.entity.PostEntity();
            post.setId(model.getPostId());
            entity.setPost(post);
        }
    }

    @Override
    public List<PostMediaEntity> getAll() {
        return postMediaRepository.findAll();
    }

    @Override
    public Optional<PostMediaEntity> getById(Integer id) {
        return postMediaRepository.findById(id);
    }

    @Override
    public PostMediaEntity update(Integer id, PostMediaModel model) {
        PostMediaEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("PostMedia not found with id: " + id));

        mapModelToEntity(model, existing);

        if (model.getFile() != null && !model.getFile().isEmpty()) {
            String fileName = fileStorageService.storeFile(model.getFile());
            existing.setMediaUrl(fileName);
        } else if (model.getMediaUrl() != null) {
            existing.setMediaUrl(model.getMediaUrl());
        }

        return postMediaRepository.save(existing);
    }

    @Override
    public PostMediaEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file) {
        PostMediaEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("PostMedia not found with id: " + id));

        if (file != null && !file.isEmpty()) {
            // Cleanup old file
            fileStorageService.deleteFile(existing.getMediaUrl());

            String fileName = fileStorageService.storeFile(file);
            existing.setMediaUrl(fileName);
            return postMediaRepository.save(existing);
        }
        throw new RuntimeException("File is empty or null");
    }

    @Override
    public void delete(Integer id) {
        postMediaRepository.deleteById(id);
    }
}
