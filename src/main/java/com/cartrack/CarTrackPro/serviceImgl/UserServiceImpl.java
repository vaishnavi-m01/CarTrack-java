package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.UserEntity;
import com.cartrack.CarTrackPro.exception.DuplicateResourceException;
import com.cartrack.CarTrackPro.repository.UserRepository;
import com.cartrack.CarTrackPro.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final com.cartrack.CarTrackPro.service.FileStorageService fileStorageService;

    @Override
    public UserEntity createUser(com.cartrack.CarTrackPro.model.UserModel model) {
        UserEntity user = new UserEntity();
        mapModelToEntity(model, user);
        user.setId(null);
        try {
            return userRepository.save(user);
        } catch (DataIntegrityViolationException e) {
            String message = e.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                throw new DuplicateResourceException("A user with the email '" + model.getEmail() + "' already exists");
            }
            throw new DuplicateResourceException("Failed to create user");
        }
    }

    private void mapModelToEntity(com.cartrack.CarTrackPro.model.UserModel model, UserEntity entity) {
        if (model.getUsername() != null)
            entity.setUsername(model.getUsername());
        if (model.getEmail() != null)
            entity.setEmail(model.getEmail());
        if (model.getPassword() != null)
            entity.setPassword(model.getPassword());
        if (model.getActiveStatus() != null)
            entity.setActiveStatus(model.getActiveStatus());

        if (model.getRoleId() != null) {
            com.cartrack.CarTrackPro.entity.RoleEntity role = new com.cartrack.CarTrackPro.entity.RoleEntity();
            role.setId(model.getRoleId());
            entity.setRole(role);
        }
    }

    @Override
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<UserEntity> getUserById(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    public UserEntity updateUser(Integer id, com.cartrack.CarTrackPro.model.UserModel model) {
        UserEntity existingUser = getUserById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        mapModelToEntity(model, existingUser);

        try {
            return userRepository.save(existingUser);
        } catch (DataIntegrityViolationException e) {
            String message = e.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                throw new DuplicateResourceException("A user with the email '" + model.getEmail() + "' already exists");
            }
            throw new DuplicateResourceException("Failed to update user");
        }
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    @Override
    public void updateProfileImage(Integer id, String imageUrl) {
        UserEntity user = getUserById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        user.setProfilePicUrl(imageUrl);
        userRepository.save(user);
    }

    @Override
    public UserEntity uploadProfilePic(Integer id, org.springframework.web.multipart.MultipartFile file) {
        UserEntity user = getUserById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        if (file != null && !file.isEmpty()) {
            // Cleanup old file
            fileStorageService.deleteFile(user.getProfilePicUrl());

            String fileName = fileStorageService.storeFile(file);
            user.setProfilePicUrl(fileName);
            return userRepository.save(user);
        }
        throw new RuntimeException("File is empty or null");
    }
}
