package com.cartrack.CarTrackPro.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.cartrack.CarTrackPro.enums.InsuranceStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "insurance_policies", uniqueConstraints = {
		@UniqueConstraint(columnNames = "policy_number")
})
@JsonPropertyOrder({ "id", "vehicleId", "policyNumber", "InsuranceProvider", "premiumAmount", "policyStartDate",
		"expiryDate",
		"policyFileUrl", "status", "createdAt", "updatedAt" })
@EntityListeners(AuditingEntityListener.class)
public class InsuranceEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "vehicle_id", nullable = false)
	@JsonIgnore
	private VehicleEntity vehicle;

	@Column(name = "policy_number", nullable = false, length = 100, unique = true)
	private String policyNumber;

	@Column(name = "insurance_provider", length = 100)
	private String InsuranceProvider;

	@Column(name = "premium_amount")
	private BigDecimal premiumAmount;

	@Column(name = "policy_start_date")
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate policyStartDate;

	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate expiryDate;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private InsuranceStatus status = InsuranceStatus.ACTIVE;

	@Column(name = "policy_file_url", length = 500)
	private String policyFileUrl;

	public String getPolicyFileUrl() {
		if (policyFileUrl == null || policyFileUrl.isEmpty() || policyFileUrl.startsWith("http")) {
			return policyFileUrl;
		}
		try {
			return org.springframework.web.servlet.support.ServletUriComponentsBuilder.fromCurrentContextPath()
					.path("/uploads/")
					.path(policyFileUrl)
					.toUriString();
		} catch (Exception e) {
			return policyFileUrl;
		}
	}

	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	@CreatedDate
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;

	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	@LastModifiedDate
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@JsonProperty("vehicleId")
	public Integer getVehicleId() {
		return vehicle != null ? vehicle.getId() : null;
	}

	@JsonProperty("vehicleId")
	public void setVehicleId(Integer vehicleId) {
		if (vehicleId != null && vehicleId != 0) {
			this.vehicle = new VehicleEntity();
			this.vehicle.setId(vehicleId);
		} else {
			this.vehicle = null;
		}
	}
}
