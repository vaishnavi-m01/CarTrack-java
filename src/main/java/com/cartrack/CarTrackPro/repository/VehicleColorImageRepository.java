package com.cartrack.CarTrackPro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.VehicleColorImageEntity;

@Repository
public interface VehicleColorImageRepository extends JpaRepository<VehicleColorImageEntity, Integer> {
    List<VehicleColorImageEntity> findByVehicleColor_Id(Integer vehicleColorId);
}
