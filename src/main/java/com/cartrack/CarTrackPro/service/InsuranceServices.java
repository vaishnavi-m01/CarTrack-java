package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.InsuranceEntity;
import com.cartrack.CarTrackPro.model.InsuranceModel;

public interface InsuranceServices {

	InsuranceEntity save(InsuranceModel insurance);

	InsuranceEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file);

	List<InsuranceEntity> getAll(Integer vehicleId);

	Optional<InsuranceEntity> getById(Integer id);

	InsuranceEntity update(Integer id, InsuranceModel insurance);

	List<InsuranceEntity> getExpiringSoon(int days);

	void deleteInsurance(Integer id);

}
