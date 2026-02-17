package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.VehicleTypeEntity;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;
import com.cartrack.CarTrackPro.repository.VehicleTypeRepository;
import com.cartrack.CarTrackPro.service.VehicleTypeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehicleTypeServiceImpl implements VehicleTypeService {

	private final VehicleTypeRepository vehicleTypeRepository;

	@Override
	public VehicleTypeEntity createVehicleType(VehicleTypeEntity vehicleType) {
		vehicleType.setId(null);
		try {
			return vehicleTypeRepository.save(vehicleType);
		} catch (DataIntegrityViolationException e) {
			String message = e.getMessage();
			if (message != null && message.contains("Duplicate entry")) {
				String[] parts = message.split("'");
				if (parts.length >= 2) {
					String duplicateValue = parts[1];
					throw new DuplicateResourceException(
							"A vehicle type with the name '" + duplicateValue + "' already exists");
				}
			}
			throw new DuplicateResourceException("This vehicle type already exists");
		}
	}

	@Override
	public List<VehicleTypeEntity> getAllVehicleType() {
		return vehicleTypeRepository.findAll();
	}

	@Override
	public Optional<VehicleTypeEntity> getById(Integer id) {
		return vehicleTypeRepository.findById(id);
	}

	@Override
	public VehicleTypeEntity updateVehicleType(Integer id, VehicleTypeEntity entity) {
		VehicleTypeEntity existing = getById(id)
				.orElseThrow(() -> new RuntimeException("Vehicle Type not found with id: " + id));
		existing.setName(entity.getName());
		return vehicleTypeRepository.save(existing);
	}

	@Override
	public void deleteVehicleType(Integer id) {
		vehicleTypeRepository.deleteById(id);
	}

}
