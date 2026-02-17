package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.VehicleCategoriesEntity;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;

import com.cartrack.CarTrackPro.repository.VehicleCategoriesRepository;
import com.cartrack.CarTrackPro.service.VehicleCategoriesService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehicleCategoryServiceImgl implements VehicleCategoriesService {

	private final VehicleCategoriesRepository vehicleCategoriesRepository;

	@Override
	public VehicleCategoriesEntity createVehicleCategories(VehicleCategoriesEntity vehicleCategories) {
		vehicleCategories.setId(null);
		try {
			return vehicleCategoriesRepository.save(vehicleCategories);
		} catch (DataIntegrityViolationException e) {
			String message = e.getMessage();
			if (message != null && message.contains("Duplicate entry")) {
				throw new DuplicateResourceException(
						"A vehicle category with the name '" + vehicleCategories.getName() + "' already exists");
			}
			throw new DuplicateResourceException("Failed to create vehicle category");
		}
	}

	@Override
	public List<VehicleCategoriesEntity> getAllVehicleCategories() {
		return vehicleCategoriesRepository.findAll();

	}

	@Override
	public Optional<VehicleCategoriesEntity> getVehicleCategoriesById(Integer id) {
		return vehicleCategoriesRepository.findById(id);
	}

	@Override
	public VehicleCategoriesEntity updateVehicleCategories(Integer id, VehicleCategoriesEntity entity) {
		VehicleCategoriesEntity existing = getVehicleCategoriesById(id)
				.orElseThrow(() -> new RuntimeException("vehicle Category not found with id: " + id));
		existing.setName(entity.getName());
		existing.setDescription(entity.getDescription());
		try {
			return vehicleCategoriesRepository.save(existing);
		} catch (DataIntegrityViolationException e) {
			String message = e.getMessage();
			if (message != null && message.contains("Duplicate entry")) {
				throw new DuplicateResourceException(
						"A vehicle category with the name '" + entity.getName() + "' already exists");
			}
			throw new DuplicateResourceException("Failed to update vehicle category");
		}
	}

	@Override
	public void deleteVehicleCategories(Integer id) {
		vehicleCategoriesRepository.deleteById(id);
	}

}
