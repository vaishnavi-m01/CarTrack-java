package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.DocumentEntity;

public interface DocumentService {
    DocumentEntity createDocument(DocumentEntity document);

    List<DocumentEntity> getAllDocuments(Integer vehicleId);

    List<DocumentEntity> getDocumentsByVehicleId(Integer vehicleId);

    Optional<DocumentEntity> getById(Integer id);

    DocumentEntity updateDocument(Integer id, DocumentEntity document);

    void deleteDocument(Integer id);
}
