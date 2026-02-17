package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.cartrack.CarTrackPro.entity.DocumentFileEntity;
import com.cartrack.CarTrackPro.model.DocumentFileModel;
import com.cartrack.CarTrackPro.repository.DocumentFileRepository;
import com.cartrack.CarTrackPro.service.DocumentFileService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentFileServiceImgl implements DocumentFileService {

    private final DocumentFileRepository documentFileRepository;
    private final com.cartrack.CarTrackPro.service.FileStorageService fileStorageService;

    @Override
    public DocumentFileEntity createDocumentFile(DocumentFileModel model) {
        DocumentFileEntity entity = new DocumentFileEntity();
        mapModelToEntity(model, entity);
        entity.setId(null);

        if (model.getFile() != null && !model.getFile().isEmpty()) {
            String fileName = fileStorageService.storeFile(model.getFile());
            entity.setFileUrl(fileName);
        }

        return documentFileRepository.save(entity);
    }

    @Override
    public DocumentFileEntity updateDocumentFile(Integer id, DocumentFileModel model) {
        DocumentFileEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("DocumentFile not found with id: " + id));

        mapModelToEntity(model, existing);

        if (model.getFile() != null && !model.getFile().isEmpty()) {
            String fileName = fileStorageService.storeFile(model.getFile());
            existing.setFileUrl(fileName);
        }

        return documentFileRepository.save(existing);
    }

    private void mapModelToEntity(DocumentFileModel model, DocumentFileEntity entity) {
        if (model.getFileUrl() != null)
            entity.setFileUrl(model.getFileUrl());

        if (model.getDocumentId() != null) {
            com.cartrack.CarTrackPro.entity.DocumentEntity document = new com.cartrack.CarTrackPro.entity.DocumentEntity();
            document.setId(model.getDocumentId());
            entity.setDocument(document);
        }
    }

    @Override
    public List<DocumentFileEntity> getAllDocumentFiles() {
        return documentFileRepository.findAll();
    }

    @Override
    public List<DocumentFileEntity> getFilesByDocumentId(Integer documentId) {
        return documentFileRepository.findByDocument_Id(documentId);
    }

    @Override
    public Optional<DocumentFileEntity> getById(Integer id) {
        return documentFileRepository.findById(id);
    }

    @Override
    public DocumentFileEntity uploadFile(Integer id, org.springframework.web.multipart.MultipartFile file) {
        DocumentFileEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("DocumentFile not found with id: " + id));

        if (file != null && !file.isEmpty()) {
            // Cleanup old file
            fileStorageService.deleteFile(existing.getFileUrl());

            String fileName = fileStorageService.storeFile(file);
            existing.setFileUrl(fileName);
            return documentFileRepository.save(existing);
        }
        throw new RuntimeException("File is empty or null");
    }

    @Override
    public void deleteDocumentFile(Integer id) {
        documentFileRepository.deleteById(id);
    }
}
