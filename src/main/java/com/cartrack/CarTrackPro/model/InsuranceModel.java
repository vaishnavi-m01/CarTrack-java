package com.cartrack.CarTrackPro.model;

import com.cartrack.CarTrackPro.enums.InsuranceStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Schema(name = "InsuranceModel", description = "Model for creating or updating insurance policies")
public class InsuranceModel {
    private Integer id;
    private Integer vehicleId;
    private String policyNumber;
    private String insuranceProvider;
    private BigDecimal premiumAmount;
    private LocalDate policyStartDate;
    private LocalDate expiryDate;
    private InsuranceStatus status;
}
