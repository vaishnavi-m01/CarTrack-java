package com.cartrack.CarTrackPro.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.cartrack.CarTrackPro.entity.FuelLogEntity;
import com.cartrack.CarTrackPro.service.FuelLogService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/fuel-logs")
@RequiredArgsConstructor
public class FuelLogController {

    private final FuelLogService fuelLogService;

    @PostMapping
    public ResponseEntity<FuelLogEntity> createLog(@RequestBody FuelLogEntity log) {
        return ResponseEntity.ok(fuelLogService.createLog(log));
    }

    @GetMapping
    public ResponseEntity<List<FuelLogEntity>> getAll(
            @RequestParam(name = "vehicleId", required = false) Integer vehicleId) {
        return ResponseEntity.ok(fuelLogService.getAllLogs(vehicleId));
    }

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<FuelLogEntity>> getByVehicleId(@PathVariable("vehicleId") Integer vehicleId) {
        return ResponseEntity.ok(fuelLogService.getLogsByVehicleId(vehicleId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuelLogEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(fuelLogService.getById(id).orElse(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuelLogEntity> updateLog(@PathVariable("id") Integer id, @RequestBody FuelLogEntity log) {
        return ResponseEntity.ok(fuelLogService.updateLog(id, log));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLog(@PathVariable("id") Integer id) {
        fuelLogService.deleteLog(id);
        return ResponseEntity.noContent().build();
    }
}
