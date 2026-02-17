package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.VehicleCategoriesEntity;
import com.cartrack.CarTrackPro.service.VehicleCategoriesService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicle-categories")
public class VehicleCategoriesController {

    private final VehicleCategoriesService vehicleCategoriesService;

    @PostMapping
    public ResponseEntity<VehicleCategoriesEntity> create(@RequestBody VehicleCategoriesEntity vehicleCategories) {
        return ResponseEntity.ok(vehicleCategoriesService.createVehicleCategories(vehicleCategories));
    }

    @GetMapping
    public ResponseEntity<List<VehicleCategoriesEntity>> getAll() {
        return ResponseEntity.ok(vehicleCategoriesService.getAllVehicleCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleCategoriesEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(vehicleCategoriesService.getVehicleCategoriesById(id).orElse(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleCategoriesEntity> update(
            @PathVariable("id") Integer id,
            @RequestBody VehicleCategoriesEntity vehicleCategories) {
        return ResponseEntity.ok(vehicleCategoriesService.updateVehicleCategories(id, vehicleCategories));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
        vehicleCategoriesService.deleteVehicleCategories(id);
        return ResponseEntity.noContent().build();
    }
}
