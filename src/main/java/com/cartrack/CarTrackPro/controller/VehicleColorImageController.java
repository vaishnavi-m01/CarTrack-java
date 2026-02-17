package com.cartrack.CarTrackPro.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;

import com.cartrack.CarTrackPro.entity.VehicleColorImageEntity;
import com.cartrack.CarTrackPro.model.VehicleColorImageModel;
import com.cartrack.CarTrackPro.service.VehicleColorImageService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicle-color-images")
public class VehicleColorImageController {

    private final VehicleColorImageService imageService;
    private final com.fasterxml.jackson.databind.ObjectMapper objectMapper;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<VehicleColorImageEntity> createImage(
            @io.swagger.v3.oas.annotations.Parameter(description = "JSON object", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = VehicleColorImageModel.class)) @RequestPart("data") String data,
            @RequestPart(value = "file", required = false) org.springframework.web.multipart.MultipartFile file)
            throws com.fasterxml.jackson.core.JsonProcessingException {
        VehicleColorImageModel model = objectMapper.readValue(data, VehicleColorImageModel.class);
        model.setFile(file);
        return ResponseEntity.ok(imageService.createImage(model));
    }

    @GetMapping
    public ResponseEntity<List<VehicleColorImageEntity>> getAll() {
        return ResponseEntity.ok(imageService.getAllImages());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleColorImageEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(imageService.getById(id).orElse(null));
    }

    @GetMapping("/color/{colorId}")
    public ResponseEntity<List<VehicleColorImageEntity>> getByColorId(@PathVariable("colorId") Integer colorId) {
        return ResponseEntity.ok(imageService.getImagesByColorId(colorId));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<VehicleColorImageEntity> updateImage(
            @PathVariable("id") Integer id,
            @io.swagger.v3.oas.annotations.Parameter(description = "JSON object", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = VehicleColorImageModel.class)) @RequestPart("data") String data,
            @RequestPart(value = "file", required = false) org.springframework.web.multipart.MultipartFile file)
            throws com.fasterxml.jackson.core.JsonProcessingException {
        VehicleColorImageModel entity = objectMapper.readValue(data, VehicleColorImageModel.class);
        entity.setFile(file);
        return ResponseEntity.ok(imageService.updateImage(id, entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(@PathVariable("id") Integer id) {
        imageService.deleteImage(id);
        return ResponseEntity.noContent().build();
    }
}
