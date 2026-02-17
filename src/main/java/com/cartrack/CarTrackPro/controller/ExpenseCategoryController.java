package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.ExpenseCategoryEntity;
import com.cartrack.CarTrackPro.service.ExpenseCategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/expense-categories")
@RequiredArgsConstructor
public class ExpenseCategoryController {

    private final ExpenseCategoryService expenseCategoryService;

    @PostMapping
    public ResponseEntity<ExpenseCategoryEntity> createCategory(@RequestBody ExpenseCategoryEntity category) {
        return new ResponseEntity<>(expenseCategoryService.createCategory(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseCategoryEntity>> getAllCategories() {
        return ResponseEntity.ok(expenseCategoryService.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseCategoryEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(expenseCategoryService.getById(id).orElse(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseCategoryEntity> updateCategory(@PathVariable("id") Integer id,
            @RequestBody ExpenseCategoryEntity category) {
        return ResponseEntity.ok(expenseCategoryService.updateCategory(id, category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("id") Integer id) {
        expenseCategoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}
