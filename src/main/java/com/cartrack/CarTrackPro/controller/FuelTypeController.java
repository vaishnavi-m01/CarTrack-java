package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cartrack.CarTrackPro.entity.FuelTypeEntity;
import com.cartrack.CarTrackPro.service.FuelTypeService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/fuelType")
public class FuelTypeController {

	private final FuelTypeService fuelTypeService;

	@PostMapping
	public ResponseEntity<FuelTypeEntity> createFuelType(@RequestBody FuelTypeEntity entity) {
		return ResponseEntity.ok(fuelTypeService.createFuelType(entity));
	}

	@GetMapping
	public ResponseEntity<List<FuelTypeEntity>> getAll() {
		return ResponseEntity.ok(fuelTypeService.getAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<FuelTypeEntity> getById(@PathVariable("id") Integer id) {
		return ResponseEntity.ok(fuelTypeService.getById(id).orElse(null));
	}

	@PutMapping("/{id}")
	public ResponseEntity<FuelTypeEntity> updateFuelType(@PathVariable("id") Integer id,
			@RequestBody FuelTypeEntity entity) {
		return ResponseEntity.ok(fuelTypeService.updateFuelType(id, entity));

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteFuelType(@PathVariable("id") Integer id) {
		fuelTypeService.deleteFuelType(id);
		return ResponseEntity.noContent().build();
	}
}
