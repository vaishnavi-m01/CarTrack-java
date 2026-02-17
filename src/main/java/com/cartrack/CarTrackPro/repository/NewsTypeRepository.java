package com.cartrack.CarTrackPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.NewsTypeEntity;

@Repository
public interface NewsTypeRepository extends JpaRepository<NewsTypeEntity, Integer> {
}
