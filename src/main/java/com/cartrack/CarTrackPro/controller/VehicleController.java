package com.cartrack.CarTrackPro.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.VehicleEntity;
import com.cartrack.CarTrackPro.model.VehicleModel;
import com.cartrack.CarTrackPro.service.VehicleService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public VehicleEntity createVehicle(@RequestBody VehicleModel vehicle) {
        return vehicleService.createVehicle(vehicle);
    }

    @GetMapping
    public ResponseEntity<List<VehicleEntity>> getAll(
            @RequestParam(value = "userId", required = false) Integer userId) {
        return ResponseEntity.ok(vehicleService.getAllVehicles(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(vehicleService.getById(id).orElse(null));
    }

    @GetMapping("/registration/{registration}")
    public ResponseEntity<VehicleEntity> getByRegistration(@PathVariable("registration") String registration) {
        return ResponseEntity.ok(vehicleService.getByRegistration(registration));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleEntity> updateVehicle(
            @PathVariable("id") Integer id,
            @RequestBody VehicleModel vehicle) {
        return ResponseEntity.ok(vehicleService.updateVehicle(id, vehicle));
    }

    @PostMapping(value = "/{id}/image", consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<VehicleEntity> uploadVehicleImage(
            @PathVariable("id") Integer id,
            @RequestParam("file") org.springframework.web.multipart.MultipartFile file) {
        return ResponseEntity.ok(vehicleService.uploadImage(id, file));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable("id") Integer id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }
}
