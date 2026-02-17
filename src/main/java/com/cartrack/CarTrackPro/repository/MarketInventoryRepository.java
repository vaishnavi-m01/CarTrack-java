package com.cartrack.CarTrackPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cartrack.CarTrackPro.entity.MarketInventoryEntity;

public interface MarketInventoryRepository extends JpaRepository<MarketInventoryEntity, Integer> {
}
