package com.cartrack.CarTrackPro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.VehicleColorEntity;

@Repository
public interface VehicleColorRepository extends JpaRepository<VehicleColorEntity, Integer> {
    List<VehicleColorEntity> findByMarketInventory_Id(Integer marketInventoryId);
}
