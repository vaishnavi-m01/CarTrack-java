package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.RoleEntity;

public interface RoleService {

    RoleEntity createRole(RoleEntity role);

    List<RoleEntity> getAll();

    Optional<RoleEntity> getById(Integer id);

    RoleEntity updateRole(Integer id, RoleEntity role);

    void deleteRole(Integer id);

}
