package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.PostMediaEntity;
import com.cartrack.CarTrackPro.model.PostMediaModel;
import com.cartrack.CarTrackPro.service.PostMediaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/post-media")
public class PostMediaController {

    private final PostMediaService postMediaService;
    private final com.fasterxml.jackson.databind.ObjectMapper objectMapper;

    @InitBinder
    public void initBinder(org.springframework.web.bind.WebDataBinder binder) {
        binder.registerCustomEditor(Integer.class,
                new org.springframework.beans.propertyeditors.CustomNumberEditor(Integer.class, true));
        binder.registerCustomEditor(com.cartrack.CarTrackPro.enums.PostMediaType.class,
                new java.beans.PropertyEditorSupport() {
                    @Override
                    public void setAsText(String text) {
                        if (text == null || text.trim().isEmpty()) {
                            setValue(null);
                        } else {
                            setValue(com.cartrack.CarTrackPro.enums.PostMediaType.fromValue(text));
                        }
                    }
                });
    }

    @PostMapping(consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PostMediaEntity> createPostMedia(
            @io.swagger.v3.oas.annotations.Parameter(description = "JSON object", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = PostMediaModel.class)) @RequestPart("data") String data,
            @RequestPart(value = "file", required = false) org.springframework.web.multipart.MultipartFile file)
            throws com.fasterxml.jackson.core.JsonProcessingException {
        PostMediaModel postMedia = objectMapper.readValue(data, PostMediaModel.class);
        postMedia.setFile(file);
        return ResponseEntity.ok(postMediaService.create(postMedia));
    }

    @GetMapping
    public ResponseEntity<List<PostMediaEntity>> getAllPostMedia() {
        return ResponseEntity.ok(postMediaService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostMediaEntity> getPostMediaById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(postMediaService.getById(id).orElse(null));
    }

    @PutMapping(value = "/{id}", consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PostMediaEntity> updatePostMedia(
            @PathVariable("id") Integer id,
            @io.swagger.v3.oas.annotations.Parameter(description = "JSON object", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = PostMediaModel.class)) @RequestPart("data") String data,
            @RequestPart(value = "file", required = false) org.springframework.web.multipart.MultipartFile file)
            throws com.fasterxml.jackson.core.JsonProcessingException {
        PostMediaModel postMedia = objectMapper.readValue(data, PostMediaModel.class);
        postMedia.setFile(file);
        return ResponseEntity.ok(postMediaService.update(id, postMedia));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
        postMediaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
