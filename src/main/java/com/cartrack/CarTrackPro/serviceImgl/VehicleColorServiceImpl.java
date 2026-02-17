package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.VehicleColorEntity;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;
import com.cartrack.CarTrackPro.repository.VehicleColorRepository;
import com.cartrack.CarTrackPro.service.VehicleColorService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehicleColorServiceImpl implements VehicleColorService {

    private final VehicleColorRepository colorRepository;

    @Override
    public VehicleColorEntity createColor(VehicleColorEntity color) {
        color.setId(null);
        try {
            return colorRepository.save(color);
        } catch (DataIntegrityViolationException e) {
            String message = e.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                throw new DuplicateResourceException("This color already exists for this vehicle");
            }
            throw new DuplicateResourceException("Failed to create vehicle color");
        }
    }

    @Override
    public List<VehicleColorEntity> getAllColors() {
        return colorRepository.findAll();
    }

    @Override
    public Optional<VehicleColorEntity> getById(Integer id) {
        return colorRepository.findById(id);
    }

    @Override
    public List<VehicleColorEntity> getColorsByInventoryId(Integer inventoryId) {
        return colorRepository.findByMarketInventory_Id(inventoryId);
    }

    @Override
    public VehicleColorEntity updateColor(Integer id, VehicleColorEntity color) {
        VehicleColorEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle color not found with id: " + id));
        existing.setColorName(color.getColorName());
        existing.setActiveStatus(color.getActiveStatus());
        return colorRepository.save(existing);
    }

    @Override
    public void deleteColor(Integer id) {
        colorRepository.deleteById(id);
    }
}
