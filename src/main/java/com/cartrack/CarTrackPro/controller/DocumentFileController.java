package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.DocumentFileEntity;
import com.cartrack.CarTrackPro.model.DocumentFileModel;
import com.cartrack.CarTrackPro.service.DocumentFileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/document-files")
@RequiredArgsConstructor
public class DocumentFileController {

    private final com.fasterxml.jackson.databind.ObjectMapper objectMapper;
    private final DocumentFileService documentFileService;

    @InitBinder
    public void initBinder(org.springframework.web.bind.WebDataBinder binder) {
        binder.registerCustomEditor(Integer.class,
                new org.springframework.beans.propertyeditors.CustomNumberEditor(Integer.class, true));
    }

    @PostMapping(consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DocumentFileEntity> createDocumentFile(
            @io.swagger.v3.oas.annotations.Parameter(description = "JSON object", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = DocumentFileModel.class)) @RequestPart("data") String data,
            @RequestPart(value = "file", required = false) org.springframework.web.multipart.MultipartFile file)
            throws com.fasterxml.jackson.core.JsonProcessingException {
        DocumentFileModel documentFile = objectMapper.readValue(data, DocumentFileModel.class);
        documentFile.setFile(file);
        return new ResponseEntity<>(documentFileService.createDocumentFile(documentFile),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DocumentFileEntity>> getAllDocumentFiles() {
        return ResponseEntity.ok(documentFileService.getAllDocumentFiles());
    }

    @PutMapping(value = "/{id}", consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DocumentFileEntity> updateDocumentFile(
            @PathVariable("id") Integer id,
            @io.swagger.v3.oas.annotations.Parameter(description = "JSON object", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = DocumentFileModel.class)) @RequestPart("data") String data,
            @RequestPart(value = "file", required = false) org.springframework.web.multipart.MultipartFile file)
            throws com.fasterxml.jackson.core.JsonProcessingException {
        DocumentFileModel documentFile = objectMapper.readValue(data, DocumentFileModel.class);
        documentFile.setFile(file);
        return ResponseEntity.ok(documentFileService.updateDocumentFile(id, documentFile));
    }

    @GetMapping("/document/{documentId}")
    public ResponseEntity<List<DocumentFileEntity>> getByDocumentId(@PathVariable("documentId") Integer documentId) {
        return ResponseEntity.ok(documentFileService.getFilesByDocumentId(documentId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentFileEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(documentFileService.getById(id).orElse(null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocumentFile(@PathVariable("id") Integer id) {
        documentFileService.deleteDocumentFile(id);
        return ResponseEntity.noContent().build();
    }
}
