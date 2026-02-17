package com.cartrack.CarTrackPro.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.VehicleEntity;

@Repository
public interface VehicleRepository extends JpaRepository<VehicleEntity, Integer> {
    Optional<VehicleEntity> findByRegistration(String registration);

    java.util.List<VehicleEntity> findByUserId(Integer userId);
}
