package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.DocumentTypeEntity;
import com.cartrack.CarTrackPro.service.DocumentTypeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/document-types")
@RequiredArgsConstructor
public class DocumentTypeController {

    private final DocumentTypeService documentTypeService;

    @PostMapping
    public ResponseEntity<DocumentTypeEntity> createDocumentType(@RequestBody DocumentTypeEntity documentType) {
        return new ResponseEntity<>(documentTypeService.createDocumentType(documentType), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DocumentTypeEntity>> getAllDocumentTypes() {
        return ResponseEntity.ok(documentTypeService.getAllDocumentTypes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentTypeEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(documentTypeService.getById(id).orElse(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocumentTypeEntity> updateDocumentType(@PathVariable("id") Integer id,
            @RequestBody DocumentTypeEntity documentType) {
        return ResponseEntity.ok(documentTypeService.updateDocumentType(id, documentType));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocumentType(@PathVariable("id") Integer id) {
        documentTypeService.deleteDocumentType(id);
        return ResponseEntity.noContent().build();
    }
}
