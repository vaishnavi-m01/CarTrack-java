package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.ExpenseEntity;
import com.cartrack.CarTrackPro.service.ExpenseService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseEntity> createExpense(@RequestBody ExpenseEntity expense) {
        return new ResponseEntity<>(expenseService.createExpense(expense), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseEntity>> getAllExpenses(
            @RequestParam(name = "vehicleId", required = false) Integer vehicleId,
            @RequestParam(name = "categoryId", required = false) Integer categoryId,
            @RequestParam(name = "startDate", required = false) String startDate,
            @RequestParam(name = "endDate", required = false) String endDate) {
        return ResponseEntity.ok(expenseService.getAllExpenses(vehicleId, categoryId, startDate, endDate));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(expenseService.getById(id).orElse(null));
    }

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<ExpenseEntity>> getByVehicleId(@PathVariable("vehicleId") Integer vehicleId) {
        return ResponseEntity.ok(expenseService.getExpensesByVehicleId(vehicleId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseEntity> updateExpense(@PathVariable("id") Integer id,
            @RequestBody ExpenseEntity expense) {
        return ResponseEntity.ok(expenseService.updateExpense(id, expense));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable("id") Integer id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}
