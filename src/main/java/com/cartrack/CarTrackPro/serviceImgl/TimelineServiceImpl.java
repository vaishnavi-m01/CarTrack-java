package com.cartrack.CarTrackPro.serviceImgl;

import com.cartrack.CarTrackPro.entity.*;
import com.cartrack.CarTrackPro.model.TimelineResponse;
import com.cartrack.CarTrackPro.repository.*;
import com.cartrack.CarTrackPro.service.TimelineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TimelineServiceImpl implements TimelineService {

    private final FuelLogRepository fuelLogRepository;
    private final ServiceRepository serviceRepository;
    private final TripRepository tripRepository;
    private final ExpenseRepository expenseRepository;

    @Override
    public List<TimelineResponse> getVehicleTimeline(Integer vehicleId) {
        List<TimelineResponse> timeline = new ArrayList<>();

        // 1. Add Fuel Logs
        fuelLogRepository.findByVehicle_Id(vehicleId).forEach(fuel -> {
            timeline.add(TimelineResponse.builder()
                    .id("fuel_" + fuel.getId())
                    .type("FUEL")
                    .title("Fuel Refill")
                    .subTitle(fuel.getIsFullTank() ? "Full Tank" : "Partial Refill")
                    .amount(fuel.getTotalCost())
                    .odometer(fuel.getOdometer())
                    .date(fuel.getDate())
                    .extraDetails(fuel.getLiters() + "L")
                    .build());
        });

        // 2. Add Service Logs
        serviceRepository.findByVehicle_Id(vehicleId).forEach(service -> {
            timeline.add(TimelineResponse.builder()
                    .id("service_" + service.getId())
                    .type("SERVICE")
                    .title(service.getServiceTitle())
                    .subTitle(service.getServiceCenter())
                    .amount(service.getAmount())
                    .odometer(service.getOdometer())
                    .date(service.getDate())
                    .extraDetails(service.getNote())
                    .build());
        });

        // 3. Add Trips
        tripRepository.findByVehicle_Id(vehicleId).forEach(trip -> {
            timeline.add(TimelineResponse.builder()
                    .id("trip_" + trip.getId())
                    .type("TRIP")
                    .title(trip.getTitle())
                    .subTitle(trip.getNote())
                    .odometer(trip.getDistance().intValue()) // Using distance as odometer proxy if it's just a trip
                    .date(trip.getDate().toLocalDate())
                    .extraDetails(trip.getDuration())
                    .build());
        });

        // 4. Add Expenses (Excluding Fuel and Service categories)
        expenseRepository.findByVehicle_Id(vehicleId).forEach(expense -> {
            String category = expense.getCategory() != null ? expense.getCategory().getName().toLowerCase() : "";
            if (!category.contains("fuel") && !category.contains("service")) {
                timeline.add(TimelineResponse.builder()
                        .id("expense_" + expense.getId())
                        .type("EXPENSE")
                        .title(expense.getCategory() != null ? expense.getCategory().getName() : "Other Expense")
                        .subTitle(expense.getNote())
                        .amount(expense.getAmount())
                        .date(expense.getDate())
                        .build());
            }
        });

        // Sort by date descending
        timeline.sort(Comparator.comparing(TimelineResponse::getDate).reversed());

        return timeline;
    }
}
