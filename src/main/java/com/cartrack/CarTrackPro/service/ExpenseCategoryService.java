package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.ExpenseCategoryEntity;

public interface ExpenseCategoryService {
    ExpenseCategoryEntity createCategory(ExpenseCategoryEntity category);

    List<ExpenseCategoryEntity> getAllCategories();

    Optional<ExpenseCategoryEntity> getById(Integer id);

    ExpenseCategoryEntity updateCategory(Integer id, ExpenseCategoryEntity category);

    void deleteCategory(Integer id);
}
