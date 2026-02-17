package com.cartrack.CarTrackPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.InsuranceEntity;

import java.util.List;
import com.cartrack.CarTrackPro.enums.InsuranceStatus;

@Repository
public interface InsuranceRepository extends JpaRepository<InsuranceEntity, Integer> {

    List<InsuranceEntity> findByStatus(InsuranceStatus status);

    List<InsuranceEntity> findByVehicle_Id(Integer vehicleId);
}
