package com.cartrack.CarTrackPro.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cartrack.CarTrackPro.entity.ExpenseCategoryEntity;

@Repository
public interface ExpenseCategoryRepository extends JpaRepository<ExpenseCategoryEntity, Integer> {
    boolean existsByName(String name);

    Optional<ExpenseCategoryEntity> findByName(String name);
}
