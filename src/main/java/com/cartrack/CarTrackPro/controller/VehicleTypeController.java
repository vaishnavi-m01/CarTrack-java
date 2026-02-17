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

import com.cartrack.CarTrackPro.entity.VehicleTypeEntity;
import com.cartrack.CarTrackPro.service.VehicleTypeService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicle-type")
public class VehicleTypeController {

	private final VehicleTypeService vehicleTypeService;

	@PostMapping
	public ResponseEntity<VehicleTypeEntity> createVehicleType(@RequestBody VehicleTypeEntity entity) {
		return ResponseEntity.ok(vehicleTypeService.createVehicleType(entity));
	}

	@GetMapping
	public ResponseEntity<List<VehicleTypeEntity>> getAll() {
		return ResponseEntity.ok(vehicleTypeService.getAllVehicleType());
	}

	@GetMapping("/{id}")
	public ResponseEntity<VehicleTypeEntity> getById(@PathVariable("id") Integer id) {
		return ResponseEntity.ok(vehicleTypeService.getById(id).orElse(null));
	}

	@PutMapping("/{id}")
	public ResponseEntity<VehicleTypeEntity> update(
			@PathVariable("id") Integer id,
			@RequestBody VehicleTypeEntity brand) {
		return ResponseEntity.ok(vehicleTypeService.updateVehicleType(id, brand));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
		vehicleTypeService.deleteVehicleType(id);
		return ResponseEntity.noContent().build();
	}
}
