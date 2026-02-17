package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.ModelEntity;
import com.cartrack.CarTrackPro.model.ModelRequest;

public interface ModelService {

    ModelEntity createModel(ModelRequest modelRequest);

    List<ModelEntity> getAllModels();

    Optional<ModelEntity> getModelById(Integer id);

    List<ModelEntity> getModelsByBrandId(Integer brandId);

    ModelEntity updateModel(Integer id, ModelRequest modelRequest);

    void deleteModel(Integer id);
}
