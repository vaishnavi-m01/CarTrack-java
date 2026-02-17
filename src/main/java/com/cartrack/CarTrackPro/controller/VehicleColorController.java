package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.VehicleColorEntity;
import com.cartrack.CarTrackPro.service.VehicleColorService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicle-colors")
public class VehicleColorController {

    private final VehicleColorService colorService;

    @PostMapping
    public ResponseEntity<VehicleColorEntity> createColor(@RequestBody VehicleColorEntity entity) {
        return ResponseEntity.ok(colorService.createColor(entity));
    }

    @GetMapping
    public ResponseEntity<List<VehicleColorEntity>> getAll() {
        return ResponseEntity.ok(colorService.getAllColors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleColorEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(colorService.getById(id).orElse(null));
    }

    @GetMapping("/inventory/{inventoryId}")
    public ResponseEntity<List<VehicleColorEntity>> getByInventoryId(@PathVariable("inventoryId") Integer inventoryId) {
        return ResponseEntity.ok(colorService.getColorsByInventoryId(inventoryId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleColorEntity> updateColor(
            @PathVariable("id") Integer id,
            @RequestBody VehicleColorEntity entity) {
        return ResponseEntity.ok(colorService.updateColor(id, entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteColor(@PathVariable("id") Integer id) {
        colorService.deleteColor(id);
        return ResponseEntity.noContent().build();
    }
}
