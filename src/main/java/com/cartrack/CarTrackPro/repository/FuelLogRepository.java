package com.cartrack.CarTrackPro.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.cartrack.CarTrackPro.entity.FuelLogEntity;

@Repository
public interface FuelLogRepository extends JpaRepository<FuelLogEntity, Integer> {

    List<FuelLogEntity> findByVehicle_Id(Integer vehicleId);

    @Query("SELECT MAX(f.odometer) FROM FuelLogEntity f WHERE f.vehicle.id = :vehicleId")
    Integer findMaxOdometerByVehicleId(@Param("vehicleId") Integer vehicleId);
}
