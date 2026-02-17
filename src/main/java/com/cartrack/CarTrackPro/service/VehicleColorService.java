package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.VehicleColorEntity;

public interface VehicleColorService {

    VehicleColorEntity createColor(VehicleColorEntity color);

    List<VehicleColorEntity> getAllColors();

    Optional<VehicleColorEntity> getById(Integer id);

    List<VehicleColorEntity> getColorsByInventoryId(Integer inventoryId);

    VehicleColorEntity updateColor(Integer id, VehicleColorEntity color);

    void deleteColor(Integer id);
}
