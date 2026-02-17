package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.PostEntity;

public interface PostService {

	PostEntity create(PostEntity entity);

	List<PostEntity> getAll(Integer userId);

	Optional<PostEntity> getById(Integer id);

	PostEntity update(Integer id, PostEntity entity);

	void delete(Integer id);

}
