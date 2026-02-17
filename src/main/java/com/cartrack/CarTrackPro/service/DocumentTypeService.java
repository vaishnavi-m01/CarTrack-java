package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.DocumentTypeEntity;

public interface DocumentTypeService {
    DocumentTypeEntity createDocumentType(DocumentTypeEntity documentType);

    List<DocumentTypeEntity> getAllDocumentTypes();

    Optional<DocumentTypeEntity> getById(Integer id);

    DocumentTypeEntity updateDocumentType(Integer id, DocumentTypeEntity documentType);

    void deleteDocumentType(Integer id);
}
