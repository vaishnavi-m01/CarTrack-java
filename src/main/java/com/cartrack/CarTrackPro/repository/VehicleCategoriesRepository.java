package com.cartrack.CarTrackPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cartrack.CarTrackPro.entity.VehicleCategoriesEntity;

public interface VehicleCategoriesRepository  extends JpaRepository<VehicleCategoriesEntity,Integer> {

}
