package com.example.uhai_pos_api.Security.auth.service;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Security.auth.dto.AuthenticationRequest;
import com.example.uhai_pos_api.Security.auth.dto.RegisterRequest;

public interface AuthenticationService {
    ApiResponse register(RegisterRequest request);

    ApiResponse authenticate(AuthenticationRequest request);
}
