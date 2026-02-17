package com.cartrack.CarTrackPro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cartrack.CarTrackPro.entity.RoleEntity;
import com.cartrack.CarTrackPro.service.RoleService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/roles")
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<RoleEntity> createRole(@RequestBody RoleEntity entity) {
        return ResponseEntity.ok(roleService.createRole(entity));
    }

    @GetMapping
    public ResponseEntity<List<RoleEntity>> getAll() {
        return ResponseEntity.ok(roleService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleEntity> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(roleService.getById(id).orElse(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoleEntity> updateRole(@PathVariable("id") Integer id,
            @RequestBody RoleEntity entity) {
        return ResponseEntity.ok(roleService.updateRole(id, entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable("id") Integer id) {
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }
}
