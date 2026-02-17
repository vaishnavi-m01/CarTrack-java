package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.PostEntity;
import com.cartrack.CarTrackPro.repository.PostRepository;
import com.cartrack.CarTrackPro.service.PostService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostServiceImgl implements PostService {

	private final PostRepository postRepository;

	@Override
	public PostEntity create(PostEntity entity) {
		entity.setId(null);
		return postRepository.save(entity);
	}

	@Override
	public List<PostEntity> getAll(Integer userId) {
		if (userId != null && userId != 0) {
			return postRepository.findByUserId(userId);
		}
		return postRepository.findAll();
	}

	@Override
	public Optional<PostEntity> getById(Integer id) {
		return postRepository.findById(id);
	}

	@Override
	public PostEntity update(Integer id, PostEntity entity) {
		PostEntity existing = getById(id)
				.orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
		existing.setUserId(entity.getUserId());
		existing.setContent(entity.getContent());
		existing.setLocation(entity.getLocation());
		existing.setFeeling(entity.getFeeling());
		existing.setVehicleId(entity.getVehicleId());
		existing.setAllowComments(entity.getAllowComments());
		existing.setIsPublic(entity.getIsPublic());

		return postRepository.save(existing);
	}

	@Override
	public void delete(Integer id) {
		postRepository.deleteById(id);
	}

}
