package com.example.uhai_pos_api.Security.auth.service.impl;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import com.example.uhai_pos_api.Security.auth.dto.AuthenticationRequest;
import com.example.uhai_pos_api.Security.auth.dto.AuthenticationResponse;
import com.example.uhai_pos_api.Security.auth.dto.RegisterRequest;
import com.example.uhai_pos_api.Security.auth.service.AuthenticationService;
import com.example.uhai_pos_api.Security.auth.service.JwtService;
import com.example.uhai_pos_api.Security.user.entity.UserEntity;
import com.example.uhai_pos_api.Security.user.model.UserModel;
import com.example.uhai_pos_api.Security.user.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final Utils utils;

    @Override
    public ApiResponse register(RegisterRequest request) {
        try {
            if(userRepository.existsByEmail(request.getEmail()))
                throw new DataIntegrityViolationException("Email already exists");

            if(userRepository.existsByPhone(request.getPhone()))
                throw new DataIntegrityViolationException("Phone number already exists");

            if(userRepository.existsByName(request.getUsername()))
                throw new DataIntegrityViolationException("Username already exists");

            UserEntity entity = new UserEntity();
            entity.setName(request.getUsername());
            entity.setEmail(request.getEmail());
            entity.setPassword(request.getPassword());
            entity.setPhone(request.getPhone());
            entity.setCompanyName(request.getCompanyName());
            entity.setRoleId(request.getRoleId());
            entity.setIsActive(0);
            entity.setIsDeleted(0);
            entity.setPosAccountId(request.getPosAccountId());
            entity.setCreatedAt(LocalDateTime.now());

            UserEntity savedUserEntity = userRepository.save(entity);

            ApiResponse apiResponse = new ApiResponse();

            apiResponse.setStatusCode("0");
            apiResponse.setData(createAuthResponse(savedUserEntity));
            apiResponse.setMessage("User created successfully");

            return apiResponse;

        } catch (AuthenticationException e) {
            log.error("Registration failed: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public ApiResponse authenticate(AuthenticationRequest request) {
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );

            UserEntity userEntity = getUserDetails(request.getUsername());

            ApiResponse apiResponse = new ApiResponse();

            apiResponse.setStatusCode("0");
            apiResponse.setData(createAuthResponse(userEntity));
            apiResponse.setMessage("User logged in successfully");

            return apiResponse;

        } catch (AuthenticationException e) {
            log.error("Authentication failed: {}", e.getMessage());
            throw e;
        }
    }
    
    private UserEntity getUserDetails(String username){
        return userRepository.findByName(username)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    }

    private AuthenticationResponse createAuthResponse(UserEntity userEntity){
        return AuthenticationResponse
                .builder()
                .accessToken(jwtService.generateJwt(userEntity.getName()))
                .expiresIn(3599)
                .build();
    }

}
