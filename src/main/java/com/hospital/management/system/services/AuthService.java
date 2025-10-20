package com.hospital.management.system.services;

import com.hospital.management.system.requests.LoginRequest;
import com.hospital.management.system.requests.RegisterRequest;
import com.hospital.management.system.responses.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    void register(RegisterRequest request);
}

