package com.cartrack.CarTrackPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.SellerProfileEntity;
import java.util.Optional;

@Repository
public interface SellerProfileRepository extends JpaRepository<SellerProfileEntity, Integer> {
    Optional<SellerProfileEntity> findByUser_Id(Integer userId);
}
