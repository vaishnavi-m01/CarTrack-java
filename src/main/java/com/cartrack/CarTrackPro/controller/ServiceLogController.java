package com.cartrack.CarTrackPro.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.ServiceEntity;
import com.cartrack.CarTrackPro.service.ServiceLogService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/services")
@RequiredArgsConstructor
public class ServiceLogController {

    private final ServiceLogService serviceLogService;

    @PostMapping
    public ResponseEntity<ServiceEntity> createService(@RequestBody ServiceEntity service) {
        return ResponseEntity.ok(serviceLogService.createService(service));
    }

    @GetMapping
    public ResponseEntity<List<ServiceEntity>> getAll(
            @RequestParam(name = "vehicleId", required = false) Integer vehicleId) {
        return ResponseEntity.ok(serviceLogService.getAllServices(vehicleId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(serviceLogService.getById(id).orElse(null));
    }

    @GetMapping("/upcoming/{vehicleId}")
    public ResponseEntity<?> getUpcomingService(@PathVariable("vehicleId") Integer vehicleId) {
        return ResponseEntity.ok(serviceLogService.getUpcomingService(vehicleId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceEntity> updateService(@PathVariable("id") Integer id,
            @RequestBody ServiceEntity service) {
        return ResponseEntity.ok(serviceLogService.updateService(id, service));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable("id") Integer id) {
        serviceLogService.deleteService(id);
        return ResponseEntity.noContent().build();
    }
}
