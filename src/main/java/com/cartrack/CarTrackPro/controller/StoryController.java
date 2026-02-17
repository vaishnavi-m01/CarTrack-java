package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.StoryEntity;
import com.cartrack.CarTrackPro.model.StoryModel;
import com.cartrack.CarTrackPro.service.StoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/story")
public class StoryController {

    private final StoryService storyService;
    private final ObjectMapper objectMapper;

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
        binder.registerCustomEditor(java.util.Map.class, "captionMetadata", new java.beans.PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                try {
                    if (text == null || text.trim().isEmpty() || text.equals("{}")) {
                        setValue(new java.util.HashMap<>());
                    } else {
                        setValue(objectMapper.readValue(text,
                                new com.fasterxml.jackson.core.type.TypeReference<java.util.Map<String, Object>>() {
                                }));
                    }
                } catch (Exception e) {
                    throw new IllegalArgumentException("Invalid JSON format for captionMetadata: " + text, e);
                }
            }
        });
    }

    @PostMapping(consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<StoryEntity> create(
            @io.swagger.v3.oas.annotations.Parameter(description = "JSON object", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = StoryModel.class)) @RequestPart("data") String data,
            @RequestPart(value = "file", required = false) org.springframework.web.multipart.MultipartFile file)
            throws com.fasterxml.jackson.core.JsonProcessingException {
        StoryModel story = objectMapper.readValue(data, StoryModel.class);
        story.setFile(file);
        return ResponseEntity.ok(storyService.create(story));
    }

    @PutMapping(value = "/{id}", consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<StoryEntity> update(
            @PathVariable("id") Integer id,
            @io.swagger.v3.oas.annotations.Parameter(description = "JSON object", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = StoryModel.class)) @RequestPart("data") String data,
            @RequestPart(value = "file", required = false) org.springframework.web.multipart.MultipartFile file)
            throws com.fasterxml.jackson.core.JsonProcessingException {
        StoryModel story = objectMapper.readValue(data, StoryModel.class);
        story.setFile(file);
        return ResponseEntity.ok(storyService.update(id, story));
    }

    @GetMapping
    public ResponseEntity<List<StoryEntity>> getAllStories(
            @RequestParam(value = "userId", required = false) Integer userId) {
        return ResponseEntity.ok(storyService.getAll(userId));
    }

    @GetMapping("/active")
    public ResponseEntity<List<StoryEntity>> getActiveStories() {
        return ResponseEntity.ok(storyService.getActiveStories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoryEntity> getById(@PathVariable("id") Integer id) {
        return storyService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
        storyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
