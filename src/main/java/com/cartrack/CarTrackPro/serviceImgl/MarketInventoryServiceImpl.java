package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.FuelTypeEntity;
import com.cartrack.CarTrackPro.entity.MarketInventoryEntity;
import com.cartrack.CarTrackPro.entity.ModelEntity;
import com.cartrack.CarTrackPro.entity.UserEntity;
import com.cartrack.CarTrackPro.entity.VehicleCategoriesEntity;
import com.cartrack.CarTrackPro.entity.VehicleTypeEntity;
import com.cartrack.CarTrackPro.exception.ResourceNotFoundException;
import com.cartrack.CarTrackPro.model.MarketInventoryRequest;
import com.cartrack.CarTrackPro.repository.FuelTypeRepository;
import com.cartrack.CarTrackPro.repository.MarketInventoryRepository;
import com.cartrack.CarTrackPro.repository.ModelRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.cartrack.CarTrackPro.repository.UserRepository;
import com.cartrack.CarTrackPro.repository.VehicleCategoriesRepository;
import com.cartrack.CarTrackPro.repository.VehicleTypeRepository;
import com.cartrack.CarTrackPro.service.MarketInventoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MarketInventoryServiceImpl implements MarketInventoryService {

    private final MarketInventoryRepository inventoryRepository;
    private final VehicleTypeRepository vehicleTypeRepository;
    private final FuelTypeRepository fuelTypeRepository;
    private final ModelRepository modelRepository;
    private final VehicleCategoriesRepository categoryRepository;
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    @Override
    public MarketInventoryEntity createInventory(MarketInventoryRequest request) {
        MarketInventoryEntity entity = new MarketInventoryEntity();
        mapRequestToEntity(request, entity);
        return inventoryRepository.save(entity);
    }

    @Override
    public List<MarketInventoryEntity> getAllInventory() {
        return inventoryRepository.findAll();
    }

    @Override
    public Optional<MarketInventoryEntity> getInventoryById(Integer id) {
        return inventoryRepository.findById(id);
    }

    @Override
    public MarketInventoryEntity updateInventory(Integer id, MarketInventoryRequest request) {
        MarketInventoryEntity entity = getInventoryById(id)
                .orElseThrow(() -> new RuntimeException("Inventory item not found with id: " + id));
        mapRequestToEntity(request, entity);
        return inventoryRepository.save(entity);
    }

    @Override
    public void deleteInventory(Integer id) {
        inventoryRepository.deleteById(id);
    }

    private void mapRequestToEntity(MarketInventoryRequest request, MarketInventoryEntity entity) {
        VehicleTypeEntity vehicleType = vehicleTypeRepository.findById(request.getVehicleTypeId())
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "VehicleType not found with id: " + request.getVehicleTypeId()));

        FuelTypeEntity fuelType = fuelTypeRepository.findById(request.getFuelTypeId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("FuelType not found with id: " + request.getFuelTypeId()));

        ModelEntity model = modelRepository.findById(request.getModelId())
                .orElseThrow(() -> new ResourceNotFoundException("Model not found with id: " + request.getModelId()));

        if (request.getCategoryId() != null && request.getCategoryId() != 0) {
            VehicleCategoriesEntity category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Category not found with id: " + request.getCategoryId()));
            entity.setCategory(category);
        } else {
            entity.setCategory(null);
        }

        UserEntity user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + request.getUserId()));

        entity.setUser(user);
        entity.setVehicleName(request.getVehicleName());

        entity.setVehicleType(vehicleType);
        entity.setModel(model);
        entity.setFuelType(fuelType);
        entity.setYear(request.getYear());
        entity.setPriceNumeric(request.getPriceNumeric());
        entity.setEmiDisplay(request.getEmiDisplay());
        entity.setImageUrl(request.getImageUrl());

        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }

        entity.setEngineType(request.getEngineType());
        entity.setEngineCc(request.getEngineCc());
        entity.setPowerHp(request.getPowerHp());
        entity.setTorqueNm(request.getTorqueNm());
        entity.setTransmissionType(request.getTransmissionType());
        entity.setTopSpeedKmh(request.getTopSpeedKmh());

        if (request.getSpecifications() != null) {
            try {
                entity.setSpecifications(objectMapper.writeValueAsString(request.getSpecifications()));
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Failed to process specifications JSON", e);
            }
        }
    }
}
