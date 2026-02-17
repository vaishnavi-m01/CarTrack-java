package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.SellerProfileEntity;
import com.cartrack.CarTrackPro.repository.SellerProfileRepository;
import com.cartrack.CarTrackPro.service.SellerProfileService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SellerProfileServiceImpl implements SellerProfileService {

    private final SellerProfileRepository sellerProfileRepository;

    @Override
    public SellerProfileEntity save(SellerProfileEntity entity) {
        return sellerProfileRepository.save(entity);
    }

    @Override
    public Optional<SellerProfileEntity> getById(Integer id) {
        return sellerProfileRepository.findById(id);
    }

    @Override
    public Optional<SellerProfileEntity> getByUserId(Integer userId) {
        return sellerProfileRepository.findByUser_Id(userId);
    }

    @Override
    public List<SellerProfileEntity> getAll() {
        return sellerProfileRepository.findAll();
    }

    @Override
    public SellerProfileEntity update(Integer id, SellerProfileEntity entity) {
        SellerProfileEntity existing = sellerProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seller profile not found with id: " + id));

        if (entity.getShopName() != null)
            existing.setShopName(entity.getShopName());
        if (entity.getPhone() != null)
            existing.setPhone(entity.getPhone());
        if (entity.getAddress() != null)
            existing.setAddress(entity.getAddress());
        if (entity.getGstNumber() != null)
            existing.setGstNumber(entity.getGstNumber());
        if (entity.getUserId() != null && entity.getUserId() != 0) {
            existing.setUserId(entity.getUserId());
        }

        return sellerProfileRepository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        sellerProfileRepository.deleteById(id);
    }
}
