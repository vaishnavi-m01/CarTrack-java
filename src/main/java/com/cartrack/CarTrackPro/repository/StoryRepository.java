package com.cartrack.CarTrackPro.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.StoryEntity;

@Repository
public interface StoryRepository extends JpaRepository<StoryEntity, Integer> {

    List<StoryEntity> findByExpiresAtAfter(LocalDateTime now);

    void deleteByExpiresAtBefore(LocalDateTime now);

    java.util.List<StoryEntity> findByUserId(Integer userId);
}
