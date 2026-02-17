package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.FuelLogEntity;

public interface FuelLogService {
    FuelLogEntity createLog(FuelLogEntity log);

    List<FuelLogEntity> getAllLogs(Integer vehicleId);

    List<FuelLogEntity> getLogsByVehicleId(Integer vehicleId);

    Optional<FuelLogEntity> getById(Integer id);

    FuelLogEntity updateLog(Integer id, FuelLogEntity log);

    void deleteLog(Integer id);
}
