package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.VehicleEntity;
import com.cartrack.CarTrackPro.model.VehicleModel;
import com.cartrack.CarTrackPro.repository.VehicleRepository;
import com.cartrack.CarTrackPro.service.VehicleService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final com.cartrack.CarTrackPro.service.FileStorageService fileStorageService;

    @Override
    public VehicleEntity createVehicle(VehicleModel model) {
        VehicleEntity vehicle = new VehicleEntity();
        mapModelToEntity(model, vehicle);
        vehicle.setId(null);

        if (vehicleRepository.findByRegistration(vehicle.getRegistration()).isPresent()) {
            throw new RuntimeException("Vehicle with registration " + vehicle.getRegistration() + " already exists");
        }
        return vehicleRepository.save(vehicle);
    }

    private void mapModelToEntity(com.cartrack.CarTrackPro.model.VehicleModel model, VehicleEntity entity) {
        if (model.getYear() != null)
            entity.setYear(model.getYear());
        if (model.getRegistration() != null)
            entity.setRegistration(model.getRegistration());
        if (model.getTransmission() != null) {
            try {
                entity.setTransmission(
                        com.cartrack.CarTrackPro.entity.Transmission.valueOf(model.getTransmission().toUpperCase()));
            } catch (Exception e) {
            }
        }
        if (model.getEngineCapacity() != null)
            entity.setEngineCapacity(model.getEngineCapacity());
        if (model.getColor() != null)
            entity.setColor(model.getColor());
        if (model.getPurchasePrice() != null)
            entity.setPurchasePrice(model.getPurchasePrice());
        if (model.getPurchaseDate() != null)
            entity.setPurchaseDate(model.getPurchaseDate());
        if (model.getInsuranceExpiry() != null)
            entity.setInsuranceExpiry(model.getInsuranceExpiry());

        if (model.getCustomBrandName() != null)
            entity.setCustomBrandName(model.getCustomBrandName());
        if (model.getCustomModelName() != null)
            entity.setCustomModelName(model.getCustomModelName());
        if (model.getVehicleName() != null)
            entity.setVehicleName(model.getVehicleName());
        if (model.getIsActive() != null)
            entity.setIsActive(model.getIsActive());

        if (model.getMileage() != null)
            entity.setMileage(model.getMileage());
        if (model.getFuelAvg() != null)
            entity.setFuelAvg(model.getFuelAvg());

        if (model.getUserId() != null)
            entity.setUserId(model.getUserId());
        if (model.getVehicleTypeId() != null)
            entity.setVehicleTypeId(model.getVehicleTypeId());
        if (model.getBrandId() != null)
            entity.setBrandId(model.getBrandId());
        if (model.getModelId() != null)
            entity.setModelId(model.getModelId());
        if (model.getFuelTypeId() != null)
            entity.setFuelTypeId(model.getFuelTypeId());
    }

    @Override
    public List<VehicleEntity> getAllVehicles(Integer userId) {
        if (userId != null && userId != 0) {
            return vehicleRepository.findByUserId(userId);
        }
        return vehicleRepository.findAll();
    }

    @Override
    public Optional<VehicleEntity> getById(Integer id) {
        return vehicleRepository.findById(id);
    }

    @Override
    public VehicleEntity getByRegistration(String registration) {
        return vehicleRepository.findByRegistration(registration)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with registration: " + registration));
    }

    @Override
    public VehicleEntity updateVehicle(Integer id, VehicleModel model) {
        VehicleEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));

        mapModelToEntity(model, existing);

        if (model.getImageUrl() != null) {
            existing.setImageUrl(model.getImageUrl());
        }

        return vehicleRepository.save(existing);
    }

    @Override
    public VehicleEntity uploadImage(Integer id, org.springframework.web.multipart.MultipartFile file) {
        VehicleEntity vehicle = getById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));

        if (file != null && !file.isEmpty()) {
            fileStorageService.deleteFile(vehicle.getImageUrl());
            String fileName = fileStorageService.storeFile(file);
            vehicle.setImageUrl(fileName);
            return vehicleRepository.save(vehicle);
        }
        throw new RuntimeException("File is empty or null");
    }

    @Override
    public void deleteVehicle(Integer id) {
        vehicleRepository.deleteById(id);
    }
}
