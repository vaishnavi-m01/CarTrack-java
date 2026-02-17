package com.cartrack.CarTrackPro.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import com.cartrack.CarTrackPro.entity.ExpenseEntity;

@Repository
public interface ExpenseRepository
        extends JpaRepository<ExpenseEntity, Integer>, JpaSpecificationExecutor<ExpenseEntity> {
    List<ExpenseEntity> findByVehicle_Id(Integer vehicleId);
}
