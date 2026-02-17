package com.cartrack.CarTrackPro.serviceImgl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cartrack.CarTrackPro.entity.UserEntity;
import com.cartrack.CarTrackPro.model.LoginRequest;
import com.cartrack.CarTrackPro.model.LoginResponse;
import com.cartrack.CarTrackPro.repository.UserRepository;
import com.cartrack.CarTrackPro.service.LoginService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final UserRepository userRepository;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        // Check if email exists
        Optional<UserEntity> userOptional = userRepository.findByEmail(loginRequest.getEmail());

        if (!userOptional.isPresent()) {
            // Email not found
            return new LoginResponse(
                    false,
                    "Invalid email address",
                    null);
        }

        UserEntity user = userOptional.get();

        // Check if password matches
        if (!user.getPassword().equals(loginRequest.getPassword())) {
            // Password is incorrect
            return new LoginResponse(
                    false,
                    "Invalid password",
                    null);
        }

        // Login successful
        return new LoginResponse(
                true,
                "Login successful",
                user);
    }
}
