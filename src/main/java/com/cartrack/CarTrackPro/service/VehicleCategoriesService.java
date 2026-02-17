package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.VehicleCategoriesEntity;

public interface VehicleCategoriesService {

	VehicleCategoriesEntity createVehicleCategories(VehicleCategoriesEntity vehicleCategories);

	List<VehicleCategoriesEntity> getAllVehicleCategories();

	Optional<VehicleCategoriesEntity> getVehicleCategoriesById(Integer id);

	VehicleCategoriesEntity updateVehicleCategories(Integer id, VehicleCategoriesEntity vehicleCategories);

	void deleteVehicleCategories(Integer id);

}
