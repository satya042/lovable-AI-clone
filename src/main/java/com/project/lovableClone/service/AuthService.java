package com.project.lovableClone.service;


import com.project.lovableClone.dto.auth.AuthResponse;
import com.project.lovableClone.dto.auth.LoginRequest;
import com.project.lovableClone.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
