package com.cartrack.CarTrackPro.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cartrack.CarTrackPro.entity.DocumentFileEntity;

@Repository
public interface DocumentFileRepository extends JpaRepository<DocumentFileEntity, Integer> {
    List<DocumentFileEntity> findByDocument_Id(Integer documentId);
}
