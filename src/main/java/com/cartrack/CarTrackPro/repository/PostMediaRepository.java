package com.cartrack.CarTrackPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.PostMediaEntity;

@Repository
public interface PostMediaRepository extends JpaRepository<PostMediaEntity, Integer> {
}
