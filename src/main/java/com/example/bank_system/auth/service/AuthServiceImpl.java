package com.example.bank_system.auth.service;

import com.example.bank_system.auth.dto.AuthResponse;
import com.example.bank_system.auth.dto.LoginRequest;
import com.example.bank_system.security.CustomUserDetailsService;
import com.example.bank_system.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final CustomUserDetailsService customUserDetailsService;


    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        UserDetails user =
                customUserDetailsService.loadUserByUsername(request.email());

        String token = jwtService.generateToken(user);

        return new AuthResponse(token);
    }
}
