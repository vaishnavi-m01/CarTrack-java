package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.VehicleEntity;
import com.cartrack.CarTrackPro.model.VehicleModel;

public interface VehicleService {
    VehicleEntity createVehicle(VehicleModel vehicle);

    List<VehicleEntity> getAllVehicles(Integer userId);

    Optional<VehicleEntity> getById(Integer id);

    VehicleEntity getByRegistration(String registration);

    VehicleEntity updateVehicle(Integer id, VehicleModel vehicle);

    VehicleEntity uploadImage(Integer id, org.springframework.web.multipart.MultipartFile file);

    void deleteVehicle(Integer id);
}
