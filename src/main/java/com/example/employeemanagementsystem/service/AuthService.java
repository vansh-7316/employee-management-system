package com.example.employeemanagementsystem.service;

import com.example.employeemanagementsystem.dto.*;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}