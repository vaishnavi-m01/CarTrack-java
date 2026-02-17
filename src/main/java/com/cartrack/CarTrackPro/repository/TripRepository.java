package com.cartrack.CarTrackPro.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cartrack.CarTrackPro.entity.TripEntity;

@Repository
public interface TripRepository extends JpaRepository<TripEntity, Integer> {
    List<TripEntity> findByVehicle_Id(Integer vehicleId);
}
