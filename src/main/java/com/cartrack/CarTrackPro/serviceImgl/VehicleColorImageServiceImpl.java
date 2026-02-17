package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.VehicleColorImageEntity;
import com.cartrack.CarTrackPro.repository.VehicleColorImageRepository;
import com.cartrack.CarTrackPro.service.VehicleColorImageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehicleColorImageServiceImpl implements VehicleColorImageService {

    private final VehicleColorImageRepository imageRepository;
    private final com.cartrack.CarTrackPro.service.FileStorageService fileStorageService;

    @Override
    public VehicleColorImageEntity createImage(com.cartrack.CarTrackPro.model.VehicleColorImageModel model) {
        VehicleColorImageEntity image = new VehicleColorImageEntity();
        mapModelToEntity(model, image);
        image.setId(null);
        if (model.getFile() != null && !model.getFile().isEmpty()) {
            String fileName = fileStorageService.storeFile(model.getFile());
            image.setImageUrl(fileName);
        }

        return imageRepository.save(image);
    }

    @Override
    public VehicleColorImageEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file) {
        VehicleColorImageEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle color image not found with id: " + id));

        if (file != null && !file.isEmpty()) {
            // Cleanup old file
            fileStorageService.deleteFile(existing.getImageUrl());

            String fileName = fileStorageService.storeFile(file);
            existing.setImageUrl(fileName);
            return imageRepository.save(existing);
        }
        throw new RuntimeException("File is empty or null");
    }

    private void mapModelToEntity(com.cartrack.CarTrackPro.model.VehicleColorImageModel model,
            VehicleColorImageEntity entity) {
        if (model.getImageType() != null)
            entity.setImageType(model.getImageType());
        if (model.getIsPrimary() != null)
            entity.setIsPrimary(model.getIsPrimary());
        if (model.getSortOrder() != null)
            entity.setSortOrder(model.getSortOrder());
        if (model.getActiveStatus() != null)
            entity.setActiveStatus(model.getActiveStatus());

        if (model.getImageUrl() != null)
            entity.setImageUrl(model.getImageUrl());

        if (model.getVehicleColorId() != null) {
            com.cartrack.CarTrackPro.entity.VehicleColorEntity color = new com.cartrack.CarTrackPro.entity.VehicleColorEntity();
            color.setId(model.getVehicleColorId());
            entity.setVehicleColor(color);
        }
    }

    @Override
    public List<VehicleColorImageEntity> getAllImages() {
        return imageRepository.findAll();
    }

    @Override
    public Optional<VehicleColorImageEntity> getById(Integer id) {
        return imageRepository.findById(id);
    }

    @Override
    public List<VehicleColorImageEntity> getImagesByColorId(Integer colorId) {
        return imageRepository.findByVehicleColor_Id(colorId);
    }

    @Override
    public VehicleColorImageEntity updateImage(Integer id,
            com.cartrack.CarTrackPro.model.VehicleColorImageModel model) {
        VehicleColorImageEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle color image not found with id: " + id));

        mapModelToEntity(model, existing);

        if (model.getImageUrl() != null) {
            existing.setImageUrl(model.getImageUrl());
        }

        if (model.getFile() != null && !model.getFile().isEmpty()) {
            String fileName = fileStorageService.storeFile(model.getFile());
            existing.setImageUrl(fileName);
        }

        return imageRepository.save(existing);
    }

    @Override
    public void deleteImage(Integer id) {
        imageRepository.deleteById(id);
    }
}
