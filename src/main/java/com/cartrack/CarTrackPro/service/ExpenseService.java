package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.ExpenseEntity;

public interface ExpenseService {
    ExpenseEntity createExpense(ExpenseEntity expense);

    List<ExpenseEntity> getAllExpenses(Integer vehicleId, Integer categoryId, String startDate, String endDate);

    List<ExpenseEntity> getExpensesByVehicleId(Integer vehicleId);

    Optional<ExpenseEntity> getById(Integer id);

    ExpenseEntity updateExpense(Integer id, ExpenseEntity expense);

    void deleteExpense(Integer id);
}
