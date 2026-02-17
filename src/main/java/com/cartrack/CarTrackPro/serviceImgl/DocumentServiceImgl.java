package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.cartrack.CarTrackPro.entity.DocumentEntity;
import com.cartrack.CarTrackPro.repository.DocumentRepository;
import com.cartrack.CarTrackPro.service.DocumentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentServiceImgl implements DocumentService {

    private final DocumentRepository documentRepository;

    @Override
    public DocumentEntity createDocument(DocumentEntity document) {
        document.setId(null);
        return documentRepository.save(document);
    }

    @Override
    public List<DocumentEntity> getAllDocuments(Integer vehicleId) {
        if (vehicleId != null && vehicleId != 0) {
            return documentRepository.findByVehicle_Id(vehicleId);
        }
        return documentRepository.findAll();
    }

    @Override
    public List<DocumentEntity> getDocumentsByVehicleId(Integer vehicleId) {
        return documentRepository.findByVehicle_Id(vehicleId);
    }

    @Override
    public Optional<DocumentEntity> getById(Integer id) {
        return documentRepository.findById(id);
    }

    @Override
    public DocumentEntity updateDocument(Integer id, DocumentEntity document) {
        DocumentEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Document not found with id: " + id));

        existing.setVehicle(document.getVehicle());
        existing.setDocumentType(document.getDocumentType());
        existing.setTitle(document.getTitle());
        existing.setExpiryDate(document.getExpiryDate());
        existing.setAddedDate(document.getAddedDate());

        return documentRepository.save(existing);
    }

    @Override
    public void deleteDocument(Integer id) {
        documentRepository.deleteById(id);
    }
}
