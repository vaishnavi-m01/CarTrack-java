package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.cartrack.CarTrackPro.entity.DocumentTypeEntity;
import com.cartrack.CarTrackPro.repository.DocumentTypeRepository;
import com.cartrack.CarTrackPro.service.DocumentTypeService;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentTypeServiceImgl implements DocumentTypeService {

    private final DocumentTypeRepository documentTypeRepository;

    @Override
    public DocumentTypeEntity createDocumentType(DocumentTypeEntity documentType) {
        if (documentTypeRepository.existsByName(documentType.getName())) {
            throw new DuplicateResourceException(
                    "A document type with the name '" + documentType.getName() + "' already exists.");
        }
        documentType.setId(null);
        return documentTypeRepository.save(documentType);
    }

    @Override
    public List<DocumentTypeEntity> getAllDocumentTypes() {
        return documentTypeRepository.findAll();
    }

    @Override
    public Optional<DocumentTypeEntity> getById(Integer id) {
        return documentTypeRepository.findById(id);
    }

    @Override
    public DocumentTypeEntity updateDocumentType(Integer id, DocumentTypeEntity documentType) {
        DocumentTypeEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Document type not found with id: " + id));

        if (!existing.getName().equals(documentType.getName())
                && documentTypeRepository.existsByName(documentType.getName())) {
            throw new DuplicateResourceException(
                    "A document type with the name '" + documentType.getName() + "' already exists.");
        }

        existing.setName(documentType.getName());
        existing.setDescription(documentType.getDescription());

        return documentTypeRepository.save(existing);
    }

    @Override
    public void deleteDocumentType(Integer id) {
        documentTypeRepository.deleteById(id);
    }
}
