package com.cartrack.CarTrackPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.PostEntity;

@Repository
public interface PostRepository extends JpaRepository<PostEntity, Integer> {

    java.util.List<PostEntity> findByUserId(Integer userId);
}
