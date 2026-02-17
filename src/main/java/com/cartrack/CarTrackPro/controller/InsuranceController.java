package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.InsuranceEntity;
import com.cartrack.CarTrackPro.model.InsuranceModel;
import com.cartrack.CarTrackPro.service.InsuranceServices;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/insurance")
public class InsuranceController {

  private final InsuranceServices insurServices;

  @PostMapping
  public ResponseEntity<InsuranceEntity> create(
      @RequestBody InsuranceModel insurance) {
    return ResponseEntity.ok(insurServices.save(insurance));
  }

  @PostMapping(value = "/{id}/upload", consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
  public ResponseEntity<InsuranceEntity> uploadFile(
      @PathVariable("id") Integer id,
      @RequestParam("file") org.springframework.web.multipart.MultipartFile file) {
    return ResponseEntity.ok(insurServices.uploadFile(id, file));
  }

  @GetMapping
  public ResponseEntity<List<InsuranceEntity>> getAll(
      @RequestParam(name = "vehicleId", required = false) Integer vehicleId) {
    return ResponseEntity.ok(insurServices.getAll(vehicleId));
  }

  @GetMapping("/{id}")
  public ResponseEntity<InsuranceEntity> getById(@PathVariable("id") Integer id) {
    return insurServices.getById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<InsuranceEntity> update(
      @PathVariable("id") Integer id,
      @RequestBody InsuranceModel insurance) {
    return ResponseEntity.ok(insurServices.update(id, insurance));
  }

  @GetMapping("/expiring-soon")
  public ResponseEntity<List<InsuranceEntity>> getExpiringSoon(
      @org.springframework.web.bind.annotation.RequestParam(name = "days", defaultValue = "7") int days) {
    return ResponseEntity.ok(insurServices.getExpiringSoon(days));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
    insurServices.deleteInsurance(id);
    return ResponseEntity.noContent().build();
  }
}
