package com.example.uhai_pos_api.Security.auth.service;


import com.example.uhai_pos_api.Security.user.entity.UserEntity;

public interface JwtService {
    String generateJwt(UserEntity userEntity);

    Boolean validateJwt(String token);

    String extractTokenSubject(String token);
}
