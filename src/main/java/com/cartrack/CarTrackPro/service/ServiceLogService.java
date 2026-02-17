package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.ServiceEntity;

public interface ServiceLogService {
    ServiceEntity createService(ServiceEntity service);

    List<ServiceEntity> getAllServices(Integer vehicleId);

    Optional<ServiceEntity> getById(Integer id);

    ServiceEntity updateService(Integer id, ServiceEntity service);

    void deleteService(Integer id);

    Map<String, Object> getUpcomingService(Integer vehicleId);
}
