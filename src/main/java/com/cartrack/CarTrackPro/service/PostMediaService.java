package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.PostMediaEntity;
import com.cartrack.CarTrackPro.model.PostMediaModel;

public interface PostMediaService {
    PostMediaEntity create(PostMediaModel entity);

    List<PostMediaEntity> getAll();

    Optional<PostMediaEntity> getById(Integer id);

    PostMediaEntity update(Integer id, PostMediaModel entity);

    PostMediaEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file);

    void delete(Integer id);
}
