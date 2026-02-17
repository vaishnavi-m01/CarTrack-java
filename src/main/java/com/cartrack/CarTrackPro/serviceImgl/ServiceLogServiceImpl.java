package com.cartrack.CarTrackPro.serviceImgl;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.cartrack.CarTrackPro.entity.ServiceEntity;
import com.cartrack.CarTrackPro.repository.FuelLogRepository;
import com.cartrack.CarTrackPro.repository.ServiceRepository;
import com.cartrack.CarTrackPro.service.ServiceLogService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ServiceLogServiceImpl implements ServiceLogService {

    private final ServiceRepository serviceRepository;
    private final FuelLogRepository fuelLogRepository;
    private final com.cartrack.CarTrackPro.repository.ExpenseRepository expenseRepository;
    private final com.cartrack.CarTrackPro.repository.ExpenseCategoryRepository expenseCategoryRepository;
    private final com.cartrack.CarTrackPro.repository.VehicleRepository vehicleRepository;

    @Override
    public ServiceEntity createService(ServiceEntity service) {
        service.setId(null);
        ServiceEntity savedService = serviceRepository.save(service);

        // Update Vehicle Mileage
        if (service.getVehicleId() != null && service.getOdometer() != null) {
            com.cartrack.CarTrackPro.entity.VehicleEntity vehicle = vehicleRepository.findById(service.getVehicleId())
                    .orElse(null);

            if (vehicle != null) {
                Double currentMileage = vehicle.getMileage() != null ? vehicle.getMileage() : 0.0;
                if (service.getOdometer() > currentMileage) {
                    vehicle.setMileage(Double.valueOf(service.getOdometer()));
                    vehicleRepository.save(vehicle);
                }

                // --- NEW: Sync to Expenses ---
                expenseCategoryRepository.findByName("Service").ifPresent(category -> {
                    com.cartrack.CarTrackPro.entity.ExpenseEntity expense = new com.cartrack.CarTrackPro.entity.ExpenseEntity();
                    expense.setVehicle(vehicle);
                    expense.setCategory(category);
                    expense.setAmount(service.getAmount());
                    expense.setDate(service.getDate());
                    expense.setNote("Auto-synced from Service: " + service.getServiceTitle());
                    expenseRepository.save(expense);
                });
            }
        }

        return savedService;
    }

    @Override
    public List<ServiceEntity> getAllServices(Integer vehicleId) {
        if (vehicleId != null && vehicleId != 0) {
            return serviceRepository.findByVehicle_Id(vehicleId);
        }
        return serviceRepository.findAll();
    }

    @Override
    public Optional<ServiceEntity> getById(Integer id) {
        return serviceRepository.findById(id);
    }

    @Override
    public ServiceEntity updateService(Integer id, ServiceEntity service) {
        ServiceEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Service not found with id: " + id));

        existing.setServiceTitle(service.getServiceTitle());
        existing.setOdometer(service.getOdometer());
        existing.setServiceCenter(service.getServiceCenter());
        existing.setAmount(service.getAmount());
        existing.setDate(service.getDate());
        existing.setNote(service.getNote());

        return serviceRepository.save(existing);
    }

    @Override
    public void deleteService(Integer id) {
        serviceRepository.deleteById(id);
    }

    @Override
    public Map<String, Object> getUpcomingService(Integer vehicleId) {
        Map<String, Object> response = new HashMap<>();

        // 1. Get last service
        Optional<ServiceEntity> lastServiceOpt = serviceRepository.findTopByVehicle_IdOrderByDateDesc(vehicleId);

        if (lastServiceOpt.isEmpty()) {
            response.put("message", "No service history found for this vehicle. Start by logging your first service.");
            return response;
        }

        ServiceEntity lastService = lastServiceOpt.get();

        // 2. Get current odometer from fuel logs
        Integer currentOdo = fuelLogRepository.findMaxOdometerByVehicleId(vehicleId);
        if (currentOdo == null) {
            currentOdo = lastService.getOdometer(); // Fallback to last service odo
        }

        // 3. Calculate targets (+10,000 km or +6 months)
        LocalDate targetDate = lastService.getDate().plusMonths(6);
        Integer targetOdo = lastService.getOdometer() + 10000;

        // 4. Determine status
        String status = "OK";
        if (LocalDate.now().plusDays(7).isAfter(targetDate)) {
            status = "DUE_BY_DATE";
        } else if (targetOdo - currentOdo < 500) {
            status = "DUE_BY_ODOMETER";
        }

        response.put("lastServiceDate", lastService.getDate());
        response.put("lastServiceOdometer", lastService.getOdometer());
        response.put("targetDate", targetDate);
        response.put("targetOdometer", targetOdo);
        response.put("currentOdometer", currentOdo);
        response.put("status", status);

        return response;
    }
}
