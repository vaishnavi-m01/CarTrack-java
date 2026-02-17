package com.cartrack.CarTrackPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cartrack.CarTrackPro.entity.FuelTypeEntity;

public interface FuelTypeRepository extends JpaRepository<FuelTypeEntity, Integer> {

}
