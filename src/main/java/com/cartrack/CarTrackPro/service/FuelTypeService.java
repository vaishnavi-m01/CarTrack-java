package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.FuelTypeEntity;

public interface FuelTypeService {

	FuelTypeEntity createFuelType(FuelTypeEntity fuelType);

	List<FuelTypeEntity> getAll();

	Optional<FuelTypeEntity> getById(Integer id);

	FuelTypeEntity updateFuelType(Integer id, FuelTypeEntity fuelType);

	void deleteFuelType(Integer id);

}
