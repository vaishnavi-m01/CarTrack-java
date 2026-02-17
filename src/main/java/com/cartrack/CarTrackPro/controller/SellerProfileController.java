package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.SellerProfileEntity;
import com.cartrack.CarTrackPro.service.SellerProfileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/seller-profile")
public class SellerProfileController {

    private final SellerProfileService sellerProfileService;

    @PostMapping
    public ResponseEntity<SellerProfileEntity> save(@RequestBody SellerProfileEntity entity) {
        return ResponseEntity.ok(sellerProfileService.save(entity));
    }

    @GetMapping
    public ResponseEntity<List<SellerProfileEntity>> getAll() {
        return ResponseEntity.ok(sellerProfileService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SellerProfileEntity> getById(@PathVariable("id") Integer id) {
        return sellerProfileService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<SellerProfileEntity> getByUserId(@PathVariable("userId") Integer userId) {
        return sellerProfileService.getByUserId(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SellerProfileEntity> update(@PathVariable("id") Integer id,
            @RequestBody SellerProfileEntity entity) {
        return ResponseEntity.ok(sellerProfileService.update(id, entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
        sellerProfileService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
