package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import com.cartrack.CarTrackPro.entity.InsuranceEntity;
import com.cartrack.CarTrackPro.service.InsuranceServices;
import lombok.RequiredArgsConstructor;
import com.cartrack.CarTrackPro.repository.InsuranceRepository;

@Service
@RequiredArgsConstructor
public class InsuranceServiceImgl implements InsuranceServices {

	private final InsuranceRepository insuranceRepository;
	private final com.cartrack.CarTrackPro.service.FileStorageService fileStorageService;

	@Scheduled(cron = "0 0 0 * * *")
	public void checkExpirations() {
		List<InsuranceEntity> activeInsurances = insuranceRepository
				.findByStatus(com.cartrack.CarTrackPro.enums.InsuranceStatus.ACTIVE);
		java.time.LocalDate today = java.time.LocalDate.now();
		java.time.LocalDate threshold = today.plusDays(7);

		for (InsuranceEntity insurance : activeInsurances) {
			if (insurance.getExpiryDate() != null) {
				if (insurance.getExpiryDate().isBefore(today)) {
					insurance.setStatus(com.cartrack.CarTrackPro.enums.InsuranceStatus.EXPIRED);
					insuranceRepository.save(insurance);
					System.out.println("Insurance policy " + insurance.getPolicyNumber() + " MARKED AS EXPIRED");
				} else if (insurance.getExpiryDate().isBefore(threshold)) {
					// Reminder logic
					System.out.println("REMINDER: Insurance policy " + insurance.getPolicyNumber() + " is expiring on "
							+ insurance.getExpiryDate());
				}
			}
		}
	}

	@Override
	public InsuranceEntity save(com.cartrack.CarTrackPro.model.InsuranceModel model) {
		InsuranceEntity insurance = new InsuranceEntity();
		mapModelToEntity(model, insurance);
		insurance.setId(null);
		handleStatus(insurance);
		return insuranceRepository.save(insurance);
	}

	private void mapModelToEntity(com.cartrack.CarTrackPro.model.InsuranceModel model, InsuranceEntity entity) {
		if (model.getPolicyNumber() != null)
			entity.setPolicyNumber(model.getPolicyNumber());
		if (model.getInsuranceProvider() != null)
			entity.setInsuranceProvider(model.getInsuranceProvider());
		if (model.getPremiumAmount() != null)
			entity.setPremiumAmount(model.getPremiumAmount());
		if (model.getPolicyStartDate() != null)
			entity.setPolicyStartDate(model.getPolicyStartDate());
		if (model.getExpiryDate() != null)
			entity.setExpiryDate(model.getExpiryDate());
		if (model.getStatus() != null)
			entity.setStatus(model.getStatus());

		if (model.getVehicleId() != null) {
			com.cartrack.CarTrackPro.entity.VehicleEntity vehicle = new com.cartrack.CarTrackPro.entity.VehicleEntity();
			vehicle.setId(model.getVehicleId());
			entity.setVehicle(vehicle);
		}
	}

	@Override
	public List<InsuranceEntity> getAll(Integer vehicleId) {
		if (vehicleId != null && vehicleId != 0) {
			return insuranceRepository.findByVehicle_Id(vehicleId);
		}
		return insuranceRepository.findAll();
	}

	@Override
	public Optional<InsuranceEntity> getById(Integer id) {
		return insuranceRepository.findById(id);
	}

	@Override
	public InsuranceEntity update(Integer id, com.cartrack.CarTrackPro.model.InsuranceModel model) {
		InsuranceEntity existing = getById(id)
				.orElseThrow(() -> new RuntimeException("Insurance not found with id: " + id));

		mapModelToEntity(model, existing);
		handleStatus(existing);
		return insuranceRepository.save(existing);
	}

	@Override
	public InsuranceEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file) {
		InsuranceEntity existing = getById(id)
				.orElseThrow(() -> new RuntimeException("Insurance not found with id: " + id));

		if (file != null && !file.isEmpty()) {
			String fileName = fileStorageService.storeFile(file);
			existing.setPolicyFileUrl(fileName);
			return insuranceRepository.save(existing);
		}
		throw new RuntimeException("File is empty or null");
	}

	@Override
	public void deleteInsurance(Integer id) {
		insuranceRepository.deleteById(id);
	}

	@Override
	public List<InsuranceEntity> getExpiringSoon(int days) {
		java.time.LocalDate today = java.time.LocalDate.now();
		java.time.LocalDate threshold = today.plusDays(days);

		return insuranceRepository.findByStatus(com.cartrack.CarTrackPro.enums.InsuranceStatus.ACTIVE).stream()
				.filter(i -> i.getExpiryDate() != null && i.getExpiryDate().isAfter(today)
						&& i.getExpiryDate().isBefore(threshold))
				.toList();
	}

	private void handleStatus(InsuranceEntity entity) {
		if (entity.getExpiryDate() != null) {
			if (entity.getExpiryDate().isBefore(java.time.LocalDate.now())) {
				entity.setStatus(com.cartrack.CarTrackPro.enums.InsuranceStatus.EXPIRED);
			} else if (entity.getStatus() == com.cartrack.CarTrackPro.enums.InsuranceStatus.EXPIRED) {
				// If date is now valid but status was EXPIRED, reset to ACTIVE
				entity.setStatus(com.cartrack.CarTrackPro.enums.InsuranceStatus.ACTIVE);
			}
		}
	}

}
