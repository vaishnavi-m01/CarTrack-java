package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.BrandEntity;
import com.cartrack.CarTrackPro.service.BrandService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/brands")
public class BrandController {

    private final BrandService brandService;

    @PostMapping
    public ResponseEntity<BrandEntity> create(@RequestBody BrandEntity brand) {
        return ResponseEntity.ok(brandService.createBrand(brand));
    }

    @GetMapping
    public ResponseEntity<List<BrandEntity>> getAll() {
        return ResponseEntity.ok(brandService.getAllBrands());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BrandEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(brandService.getBrandById(id).orElse(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BrandEntity> update(
            @PathVariable("id") Integer id,
            @RequestBody BrandEntity brand) {
        return ResponseEntity.ok(brandService.updateBrand(id, brand));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
        brandService.deleteBrand(id);
        return ResponseEntity.noContent().build();
    }
}
