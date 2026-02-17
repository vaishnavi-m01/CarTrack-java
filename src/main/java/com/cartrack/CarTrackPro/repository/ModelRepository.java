package com.cartrack.CarTrackPro.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.ModelEntity;

@Repository
public interface ModelRepository extends JpaRepository<ModelEntity, Integer> {

    List<ModelEntity> findByBrandId(Integer brandId);

    Optional<ModelEntity> findByBrandIdAndName(Integer brandId, String name);
}
