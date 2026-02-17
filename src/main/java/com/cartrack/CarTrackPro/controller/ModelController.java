package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.ModelEntity;
import com.cartrack.CarTrackPro.model.ModelRequest;
import com.cartrack.CarTrackPro.service.ModelService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/models")
@RequiredArgsConstructor
public class ModelController {

    private final ModelService modelService;

    @PostMapping
    public ResponseEntity<ModelEntity> createModel(@RequestBody ModelRequest modelRequest) {
        return ResponseEntity.ok(modelService.createModel(modelRequest));
    }

    @GetMapping
    public ResponseEntity<List<ModelEntity>> getAllModels() {
        return ResponseEntity.ok(modelService.getAllModels());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModelEntity> getModelById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(modelService.getModelById(id).orElse(null));
    }

    @GetMapping("/brand/{brandId}")
    public ResponseEntity<List<ModelEntity>> getModelsByBrandId(@PathVariable("brandId") Integer brandId) {
        return ResponseEntity.ok(modelService.getModelsByBrandId(brandId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModelEntity> updateModel(@PathVariable("id") Integer id,
            @RequestBody ModelRequest modelRequest) {
        return ResponseEntity.ok(modelService.updateModel(id, modelRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModel(@PathVariable("id") Integer id) {
        modelService.deleteModel(id);
        return ResponseEntity.noContent().build();
    }
}
