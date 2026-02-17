package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;

import com.cartrack.CarTrackPro.entity.UserEntity;
import com.cartrack.CarTrackPro.model.UserModel;

public interface UserService {

    UserEntity createUser(UserModel user);

    List<UserEntity> getAllUsers();

    Optional<UserEntity> getUserById(Integer id);

    // Update an existing user by ID
    UserEntity updateUser(Integer id, UserModel user);

    void deleteUser(Integer id);

    void updateProfileImage(Integer id, String imageUrl);

    UserEntity uploadProfilePic(Integer id, org.springframework.web.multipart.MultipartFile file);
}
