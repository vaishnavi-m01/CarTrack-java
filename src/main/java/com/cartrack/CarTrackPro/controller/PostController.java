package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.PostEntity;
import com.cartrack.CarTrackPro.service.PostService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/post")
public class PostController {

	private final PostService postService;

	@PostMapping
	public ResponseEntity<PostEntity> create(@RequestBody PostEntity entity) {
		return ResponseEntity.ok(postService.create(entity));
	}

	@GetMapping
	public ResponseEntity<List<PostEntity>> getAll(@RequestParam(value = "userId", required = false) Integer userId) {
		return ResponseEntity.ok(postService.getAll(userId));
	}

	@GetMapping("/{id}")
	public ResponseEntity<PostEntity> getById(@PathVariable("id") Integer id) {
		return postService.getById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<PostEntity> update(@PathVariable("id") Integer id, @RequestBody PostEntity entity) {
		return ResponseEntity.ok(postService.update(id, entity));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
		postService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
