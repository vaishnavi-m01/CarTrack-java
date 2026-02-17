package com.cartrack.CarTrackPro.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cartrack.CarTrackPro.entity.ServiceEntity;

@Repository
public interface ServiceRepository extends JpaRepository<ServiceEntity, Integer> {
    Optional<ServiceEntity> findTopByVehicle_IdOrderByDateDesc(Integer vehicleId);

    java.util.List<ServiceEntity> findByVehicle_Id(Integer vehicleId);
}
