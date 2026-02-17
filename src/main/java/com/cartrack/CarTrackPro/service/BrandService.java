package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.BrandEntity;

public interface BrandService {

	BrandEntity createBrand(BrandEntity brand);

	List<BrandEntity> getAllBrands();

	Optional<BrandEntity> getBrandById(Integer id);

	BrandEntity updateBrand(Integer id, BrandEntity brand);

	void deleteBrand(Integer id);

}
