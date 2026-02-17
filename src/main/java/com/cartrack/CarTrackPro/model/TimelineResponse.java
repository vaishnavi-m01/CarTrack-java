package com.cartrack.CarTrackPro.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TimelineResponse {
    private String id;
    private String type; // "FUEL", "SERVICE", "TRIP", "EXPENSE", "REPAIR"
    private String title;
    private String subTitle;
    private BigDecimal amount;
    private Integer odometer;
    private LocalDate date;
    private Object extraDetails; // e.g., Liters for fuel, duration for trips
}
