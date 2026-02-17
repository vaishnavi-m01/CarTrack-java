package com.cartrack.CarTrackPro.model;

import com.cartrack.CarTrackPro.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {
    private boolean success;
    private String message;
    private UserEntity user;
}
