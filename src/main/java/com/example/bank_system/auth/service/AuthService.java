package com.example.bank_system.auth.service;

import com.example.bank_system.auth.dto.AuthResponse;
import com.example.bank_system.auth.dto.LoginRequest;

public interface AuthService {

    AuthResponse login(LoginRequest request);
}
