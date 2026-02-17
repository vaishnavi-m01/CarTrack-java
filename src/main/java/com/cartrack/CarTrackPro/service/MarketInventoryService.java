package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.MarketInventoryEntity;
import com.cartrack.CarTrackPro.model.MarketInventoryRequest;

public interface MarketInventoryService {
    MarketInventoryEntity createInventory(MarketInventoryRequest request);

    List<MarketInventoryEntity> getAllInventory();

    Optional<MarketInventoryEntity> getInventoryById(Integer id);

    MarketInventoryEntity updateInventory(Integer id, MarketInventoryRequest request);

    void deleteInventory(Integer id);
}
