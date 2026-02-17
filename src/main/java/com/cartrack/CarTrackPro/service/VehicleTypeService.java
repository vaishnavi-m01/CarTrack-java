package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.VehicleTypeEntity;

public interface VehicleTypeService {

	VehicleTypeEntity createVehicleType(VehicleTypeEntity entity);

	List<VehicleTypeEntity> getAllVehicleType();

	Optional<VehicleTypeEntity> getById(Integer id);

	VehicleTypeEntity updateVehicleType(Integer id, VehicleTypeEntity entity);

	void deleteVehicleType(Integer id);
}
