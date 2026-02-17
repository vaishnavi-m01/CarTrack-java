package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.RoleEntity;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;
import com.cartrack.CarTrackPro.repository.RoleRepository;
import com.cartrack.CarTrackPro.service.RoleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public RoleEntity createRole(RoleEntity role) {
        role.setId(null);
        try {
            return roleRepository.save(role);
        } catch (DataIntegrityViolationException e) {
            String message = e.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                throw new DuplicateResourceException("A role with the name '" + role.getName() + "' already exists");
            }
            throw new DuplicateResourceException("Failed to create role");
        }
    }

    @Override
    public List<RoleEntity> getAll() {
        return roleRepository.findAll();
    }

    @Override
    public Optional<RoleEntity> getById(Integer id) {
        return roleRepository.findById(id);
    }

    @Override
    public RoleEntity updateRole(Integer id, RoleEntity role) {
        RoleEntity existing = getById(id).orElseThrow(() -> new RuntimeException("Role not found with id: " + id));
        existing.setName(role.getName());
        existing.setActiveStatus(role.getActiveStatus());
        try {
            return roleRepository.save(existing);
        } catch (DataIntegrityViolationException e) {
            String message = e.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                throw new DuplicateResourceException("A role with the name '" + role.getName() + "' already exists");
            }
            throw new DuplicateResourceException("Failed to update role");
        }
    }

    @Override
    public void deleteRole(Integer id) {
        roleRepository.deleteById(id);
    }
}
