package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.BrandEntity;
import com.cartrack.CarTrackPro.entity.ModelEntity;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;
import com.cartrack.CarTrackPro.model.ModelRequest;
import com.cartrack.CarTrackPro.repository.BrandRepository;
import com.cartrack.CarTrackPro.repository.ModelRepository;
import com.cartrack.CarTrackPro.service.ModelService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ModelServiceImpl implements ModelService {

    private final ModelRepository modelRepository;
    private final BrandRepository brandRepository;

    @Override
    public ModelEntity createModel(ModelRequest modelRequest) {
        BrandEntity brand = brandRepository.findById(modelRequest.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + modelRequest.getBrandId()));

        ModelEntity model = new ModelEntity();
        model.setName(modelRequest.getName());
        model.setBrand(brand);

        try {
            return modelRepository.save(model);
        } catch (DataIntegrityViolationException e) {
            String message = e.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                throw new DuplicateResourceException(
                        "A model with the name '" + modelRequest.getName() + "' already exists for this brand");
            }
            throw new DuplicateResourceException("Failed to create model");
        }
    }

    @Override
    public List<ModelEntity> getAllModels() {
        return modelRepository.findAll();
    }

    @Override
    public Optional<ModelEntity> getModelById(Integer id) {
        return modelRepository.findById(id);
    }

    @Override
    public List<ModelEntity> getModelsByBrandId(Integer brandId) {
        return modelRepository.findByBrandId(brandId);
    }

    @Override
    public ModelEntity updateModel(Integer id, ModelRequest modelRequest) {
        ModelEntity existingModel = getModelById(id)
                .orElseThrow(() -> new RuntimeException("Model not found with id: " + id));

        BrandEntity brand = brandRepository.findById(modelRequest.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + modelRequest.getBrandId()));

        existingModel.setName(modelRequest.getName());
        existingModel.setBrand(brand);

        try {
            return modelRepository.save(existingModel);
        } catch (DataIntegrityViolationException e) {
            String message = e.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                throw new DuplicateResourceException(
                        "A model with the name '" + modelRequest.getName() + "' already exists for this brand");
            }
            throw new DuplicateResourceException("Failed to update model");
        }
    }

    @Override
    public void deleteModel(Integer id) {
        modelRepository.deleteById(id);
    }
}
