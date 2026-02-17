package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.FuelTypeEntity;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;
import com.cartrack.CarTrackPro.repository.FuelTypeRepository;
import com.cartrack.CarTrackPro.service.FuelTypeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuelTypeServiceImpl implements FuelTypeService {

	private final FuelTypeRepository fuelTypeRepository;

	@Override
	public FuelTypeEntity createFuelType(FuelTypeEntity fuelType) {
		fuelType.setId(null);
		try {
			return fuelTypeRepository.save(fuelType);
		} catch (DataIntegrityViolationException e) {
			String message = e.getMessage();
			if (message != null && message.contains("Duplicate entry")) {
				throw new DuplicateResourceException(
						"A fuel type with the name '" + fuelType.getName() + "' already exists");
			}
			throw new DuplicateResourceException("Failed to create fuel type");
		}
	}

	@Override
	public List<FuelTypeEntity> getAll() {
		return fuelTypeRepository.findAll();
	}

	@Override
	public Optional<FuelTypeEntity> getById(Integer id) {
		return fuelTypeRepository.findById(id);
	}

	@Override
	public FuelTypeEntity updateFuelType(Integer id, FuelTypeEntity entity) {
		FuelTypeEntity existing = getById(id)
				.orElseThrow(() -> new RuntimeException("Fuel Type not found with id: " + id));
		existing.setName(entity.getName());
		try {
			return fuelTypeRepository.save(existing);
		} catch (DataIntegrityViolationException e) {
			String message = e.getMessage();
			if (message != null && message.contains("Duplicate entry")) {
				throw new DuplicateResourceException(
						"A fuel type with the name '" + entity.getName() + "' already exists");
			}
			throw new DuplicateResourceException("Failed to update fuel type");
		}
	}

	@Override
	public void deleteFuelType(Integer id) {
		fuelTypeRepository.deleteById(id);
	}
}
