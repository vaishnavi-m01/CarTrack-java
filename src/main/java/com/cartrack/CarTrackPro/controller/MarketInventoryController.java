package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.MarketInventoryEntity;
import com.cartrack.CarTrackPro.model.MarketInventoryRequest;
import com.cartrack.CarTrackPro.service.MarketInventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/market-inventory")
@RequiredArgsConstructor
public class MarketInventoryController {

    private final MarketInventoryService inventoryService;

    @PostMapping
    public ResponseEntity<MarketInventoryEntity> createInventory(@RequestBody MarketInventoryRequest request) {
        return ResponseEntity.ok(inventoryService.createInventory(request));
    }

    @GetMapping
    public ResponseEntity<List<MarketInventoryEntity>> getAllInventory() {
        return ResponseEntity.ok(inventoryService.getAllInventory());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MarketInventoryEntity> getInventoryById(@PathVariable("id") Integer id) {
        return inventoryService.getInventoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.ok().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarketInventoryEntity> updateInventory(@PathVariable("id") Integer id,
            @RequestBody MarketInventoryRequest request) {
        return ResponseEntity.ok(inventoryService.updateInventory(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable("id") Integer id) {
        inventoryService.deleteInventory(id);
        return ResponseEntity.noContent().build();
    }
}
