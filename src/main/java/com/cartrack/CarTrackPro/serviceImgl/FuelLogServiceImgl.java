package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.cartrack.CarTrackPro.entity.FuelLogEntity;
import com.cartrack.CarTrackPro.repository.FuelLogRepository;
import com.cartrack.CarTrackPro.service.FuelLogService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuelLogServiceImgl implements FuelLogService {

    private final FuelLogRepository fuelLogRepository;
    private final com.cartrack.CarTrackPro.repository.VehicleRepository vehicleRepository;
    private final com.cartrack.CarTrackPro.repository.ExpenseRepository expenseRepository;
    private final com.cartrack.CarTrackPro.repository.ExpenseCategoryRepository expenseCategoryRepository;

    @Override
    public FuelLogEntity createLog(FuelLogEntity log) {
        log.setId(null);
        FuelLogEntity savedLog = fuelLogRepository.save(log);

        // Update Vehicle Mileage
        if (log.getVehicleId() != null && log.getOdometer() != null) {
            com.cartrack.CarTrackPro.entity.VehicleEntity vehicle = vehicleRepository.findById(log.getVehicleId())
                    .orElse(null);

            if (vehicle != null) {
                Double currentMileage = vehicle.getMileage() != null ? vehicle.getMileage() : 0.0;
                if (log.getOdometer() > currentMileage) {
                    vehicle.setMileage(Double.valueOf(log.getOdometer()));
                    vehicleRepository.save(vehicle);
                }

                // --- NEW: Sync to Expenses ---
                expenseCategoryRepository.findByName("Fuel").ifPresent(category -> {
                    com.cartrack.CarTrackPro.entity.ExpenseEntity expense = new com.cartrack.CarTrackPro.entity.ExpenseEntity();
                    expense.setVehicle(vehicle);
                    expense.setCategory(category);
                    expense.setAmount(log.getTotalCost());
                    expense.setDate(log.getDate());
                    expense.setNote("Auto-synced from Fuel Log: " + log.getLiters() + "L");
                    expenseRepository.save(expense);
                });
            }
        }

        return savedLog;
    }

    @Override
    public List<FuelLogEntity> getAllLogs(Integer vehicleId) {
        if (vehicleId != null && vehicleId != 0) {
            return fuelLogRepository.findByVehicle_Id(vehicleId);
        }
        return fuelLogRepository.findAll();
    }

    @Override
    public List<FuelLogEntity> getLogsByVehicleId(Integer vehicleId) {
        return fuelLogRepository.findByVehicle_Id(vehicleId);
    }

    @Override
    public Optional<FuelLogEntity> getById(Integer id) {
        return fuelLogRepository.findById(id);
    }

    @Override
    public FuelLogEntity updateLog(Integer id, FuelLogEntity log) {
        FuelLogEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Fuel log not found with id: " + id));

        existing.setDate(log.getDate());
        existing.setOdometer(log.getOdometer());
        existing.setLiters(log.getLiters());
        existing.setPricePerLiter(log.getPricePerLiter());
        existing.setIsFullTank(log.getIsFullTank());

        return fuelLogRepository.save(existing);
    }

    @Override
    public void deleteLog(Integer id) {
        fuelLogRepository.deleteById(id);
    }
}
