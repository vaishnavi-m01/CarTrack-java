package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.VehicleColorImageEntity;
import com.cartrack.CarTrackPro.model.VehicleColorImageModel;

public interface VehicleColorImageService {

        VehicleColorImageEntity createImage(VehicleColorImageModel image);

        VehicleColorImageEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file);

        List<VehicleColorImageEntity> getAllImages();

        Optional<VehicleColorImageEntity> getById(Integer id);

        List<VehicleColorImageEntity> getImagesByColorId(Integer colorId);

        VehicleColorImageEntity updateImage(Integer id, VehicleColorImageModel image);

        void deleteImage(Integer id);
}
