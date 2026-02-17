package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.cartrack.CarTrackPro.entity.ExpenseCategoryEntity;
import com.cartrack.CarTrackPro.repository.ExpenseCategoryRepository;
import com.cartrack.CarTrackPro.service.ExpenseCategoryService;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseCategoryServiceImgl implements ExpenseCategoryService {

    private final ExpenseCategoryRepository expenseCategoryRepository;

    @Override
    public ExpenseCategoryEntity createCategory(ExpenseCategoryEntity category) {
        if (expenseCategoryRepository.existsByName(category.getName())) {
            throw new DuplicateResourceException(
                    "An expense category with the name '" + category.getName() + "' already exists.");
        }
        category.setId(null);
        return expenseCategoryRepository.save(category);
    }

    @Override
    public List<ExpenseCategoryEntity> getAllCategories() {
        return expenseCategoryRepository.findAll();
    }

    @Override
    public Optional<ExpenseCategoryEntity> getById(Integer id) {
        return expenseCategoryRepository.findById(id);
    }

    @Override
    public ExpenseCategoryEntity updateCategory(Integer id, ExpenseCategoryEntity category) {
        ExpenseCategoryEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Expense category not found with id: " + id));

        if (!existing.getName().equals(category.getName())
                && expenseCategoryRepository.existsByName(category.getName())) {
            throw new DuplicateResourceException(
                    "An expense category with the name '" + category.getName() + "' already exists.");
        }

        existing.setName(category.getName());
        return expenseCategoryRepository.save(existing);
    }

    @Override
    public void deleteCategory(Integer id) {
        expenseCategoryRepository.deleteById(id);
    }
}
