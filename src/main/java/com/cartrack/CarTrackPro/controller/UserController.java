package com.cartrack.CarTrackPro.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.cartrack.CarTrackPro.entity.UserEntity;
import com.cartrack.CarTrackPro.model.UserModel;
import com.cartrack.CarTrackPro.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userServices;

    // CREATE USER (JSON)
    @PostMapping
    public ResponseEntity<UserEntity> createUser(@RequestBody UserModel user)
            throws IOException {
        return ResponseEntity.ok(userServices.createUser(user));
    }

    // UPDATE USER (JSON)
    @PutMapping("/{id}")
    public ResponseEntity<UserEntity> updateUser(
            @PathVariable("id") Integer id,
            @RequestBody UserModel userUpdate) throws IOException {
        return ResponseEntity.ok(userServices.updateUser(id, userUpdate));
    }

    // UPLOAD PROFILE PIC (MULTIPART)
    @PostMapping(value = "/{id}/upload-profile-pic", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UserEntity> uploadProfilePic(
            @PathVariable("id") Integer id,
            @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(userServices.uploadProfilePic(id, file));
    }

    // GET ALL USERS
    @GetMapping
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        return ResponseEntity.ok(userServices.getAllUsers());
    }

    // GET USER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<UserEntity> getUserById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(userServices.getUserById(id).orElse(null));
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Integer id) {
        userServices.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
