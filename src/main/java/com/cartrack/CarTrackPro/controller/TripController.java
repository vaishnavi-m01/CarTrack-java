package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.TripEntity;
import com.cartrack.CarTrackPro.service.TripService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;

    @PostMapping
    public ResponseEntity<TripEntity> createTrip(@RequestBody TripEntity trip) {
        return new ResponseEntity<>(tripService.createTrip(trip), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TripEntity>> getAllTrips(
            @RequestParam(name = "vehicleId", required = false) Integer vehicleId) {
        return ResponseEntity.ok(tripService.getAllTrips(vehicleId));
    }

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<TripEntity>> getByVehicleId(@PathVariable("vehicleId") Integer vehicleId) {
        return ResponseEntity.ok(tripService.getTripsByVehicleId(vehicleId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TripEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(tripService.getById(id).orElse(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TripEntity> updateTrip(@PathVariable("id") Integer id,
            @RequestBody TripEntity trip) {
        return ResponseEntity.ok(tripService.updateTrip(id, trip));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrip(@PathVariable("id") Integer id) {
        tripService.deleteTrip(id);
        return ResponseEntity.noContent().build();
    }
}
