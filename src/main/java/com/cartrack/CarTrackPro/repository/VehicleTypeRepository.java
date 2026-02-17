package com.cartrack.CarTrackPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cartrack.CarTrackPro.entity.VehicleTypeEntity;

public interface VehicleTypeRepository extends JpaRepository<VehicleTypeEntity,Integer> {

}
