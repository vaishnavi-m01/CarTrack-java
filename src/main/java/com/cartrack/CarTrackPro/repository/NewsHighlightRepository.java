package com.cartrack.CarTrackPro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cartrack.CarTrackPro.entity.NewsHighlightEntity;

@Repository
public interface NewsHighlightRepository extends JpaRepository<NewsHighlightEntity, Integer> {
    List<NewsHighlightEntity> findByIsTrendingTrue();

    List<NewsHighlightEntity> findByNewsType_Id(Integer typeId);
}
