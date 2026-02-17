package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.DocumentFileEntity;
import com.cartrack.CarTrackPro.model.DocumentFileModel;

public interface DocumentFileService {
    DocumentFileEntity createDocumentFile(DocumentFileModel documentFile);

    DocumentFileEntity updateDocumentFile(Integer id, DocumentFileModel documentFile);

    List<DocumentFileEntity> getAllDocumentFiles();

    List<DocumentFileEntity> getFilesByDocumentId(Integer documentId);

    Optional<DocumentFileEntity> getById(Integer id);

    DocumentFileEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file);

    void deleteDocumentFile(Integer id);
}
