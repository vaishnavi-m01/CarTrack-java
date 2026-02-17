package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.BrandEntity;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;
import com.cartrack.CarTrackPro.repository.BrandRepository;
import com.cartrack.CarTrackPro.service.BrandService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;

    @Override
    public BrandEntity createBrand(BrandEntity brand) {
        brand.setId(null); // auto increment safe
        try {
            return brandRepository.save(brand);
        } catch (DataIntegrityViolationException e) {
            String message = e.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                String[] parts = message.split("'");
                if (parts.length >= 2) {
                    String duplicateValue = parts[1];
                    throw new DuplicateResourceException(
                            "A brand with the name '" + duplicateValue + "' already exists");
                }
            }
            throw new DuplicateResourceException("This brand already exists");
        }
    }

    @Override
    public List<BrandEntity> getAllBrands() {
        return brandRepository.findAll();
    }

    @Override
    public Optional<BrandEntity> getBrandById(Integer id) {
        return brandRepository.findById(id);
    }

    @Override
    public BrandEntity updateBrand(Integer id, BrandEntity brand) {
        BrandEntity existing = getBrandById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + id));
        existing.setName(brand.getName());
        try {
            return brandRepository.save(existing);
        } catch (DataIntegrityViolationException e) {
            String message = e.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                String[] parts = message.split("'");
                if (parts.length >= 2) {
                    String duplicateValue = parts[1];
                    throw new DuplicateResourceException(
                            "A brand with the name '" + duplicateValue + "' already exists");
                }
            }
            throw new DuplicateResourceException("This brand already exists");
        }
    }

    @Override
    public void deleteBrand(Integer id) {
        brandRepository.deleteById(id);
    }
}
