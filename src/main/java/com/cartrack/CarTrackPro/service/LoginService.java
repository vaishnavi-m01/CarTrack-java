package com.cartrack.CarTrackPro.service;

import com.cartrack.CarTrackPro.model.LoginRequest;
import com.cartrack.CarTrackPro.model.LoginResponse;

public interface LoginService {

    LoginResponse login(LoginRequest loginRequest);
}
