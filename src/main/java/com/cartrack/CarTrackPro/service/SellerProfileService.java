package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.SellerProfileEntity;

public interface SellerProfileService {
    SellerProfileEntity save(SellerProfileEntity entity);

    Optional<SellerProfileEntity> getById(Integer id);

    Optional<SellerProfileEntity> getByUserId(Integer userId);

    List<SellerProfileEntity> getAll();

    SellerProfileEntity update(Integer id, SellerProfileEntity entity);

    void delete(Integer id);
}
