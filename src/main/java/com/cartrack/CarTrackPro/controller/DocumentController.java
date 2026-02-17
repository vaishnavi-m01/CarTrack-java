package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.DocumentEntity;
import com.cartrack.CarTrackPro.service.DocumentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @PostMapping
    public ResponseEntity<DocumentEntity> createDocument(@RequestBody DocumentEntity document) {
        return new ResponseEntity<>(documentService.createDocument(document), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DocumentEntity>> getAllDocuments(
            @RequestParam(name = "vehicleId", required = false) Integer vehicleId) {
        return ResponseEntity.ok(documentService.getAllDocuments(vehicleId));
    }

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<DocumentEntity>> getByVehicleId(@PathVariable("vehicleId") Integer vehicleId) {
        return ResponseEntity.ok(documentService.getDocumentsByVehicleId(vehicleId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(documentService.getById(id).orElse(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocumentEntity> updateDocument(@PathVariable("id") Integer id,
            @RequestBody DocumentEntity document) {
        return ResponseEntity.ok(documentService.updateDocument(id, document));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable("id") Integer id) {
        documentService.deleteDocument(id);
        return ResponseEntity.noContent().build();
    }
}
