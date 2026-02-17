package com.cartrack.CarTrackPro.serviceImgl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import com.cartrack.CarTrackPro.entity.ExpenseEntity;
import com.cartrack.CarTrackPro.repository.ExpenseRepository;
import com.cartrack.CarTrackPro.service.ExpenseService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImgl implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    @Override
    public ExpenseEntity createExpense(ExpenseEntity expense) {
        expense.setId(null);
        return expenseRepository.save(expense);
    }

    @Override
    public List<ExpenseEntity> getAllExpenses(Integer vehicleId, Integer categoryId, String startDate, String endDate) {
        return expenseRepository.findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (vehicleId != null && vehicleId != 0) {
                predicates.add(cb.equal(root.get("vehicle").get("id"), vehicleId));
            }

            if (categoryId != null && categoryId != 0) {
                predicates.add(cb.equal(root.get("category").get("id"), categoryId));
            }

            if (startDate != null && !startDate.isEmpty()) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("date"), LocalDate.parse(startDate)));
            }

            if (endDate != null && !endDate.isEmpty()) {
                predicates.add(cb.lessThanOrEqualTo(root.get("date"), LocalDate.parse(endDate)));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        });
    }

    @Override
    public List<ExpenseEntity> getExpensesByVehicleId(Integer vehicleId) {
        return expenseRepository.findByVehicle_Id(vehicleId);
    }

    @Override
    public Optional<ExpenseEntity> getById(Integer id) {
        return expenseRepository.findById(id);
    }

    @Override
    public ExpenseEntity updateExpense(Integer id, ExpenseEntity expense) {
        ExpenseEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found with id: " + id));

        existing.setVehicle(expense.getVehicle());
        existing.setCategory(expense.getCategory());
        existing.setAmount(expense.getAmount());
        existing.setDate(expense.getDate());
        existing.setNote(expense.getNote());

        return expenseRepository.save(existing);
    }

    @Override
    public void deleteExpense(Integer id) {
        expenseRepository.deleteById(id);
    }
}
