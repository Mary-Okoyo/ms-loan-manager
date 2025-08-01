package com.example.uhai_pos_api.Security.auth.service;


public interface JwtService {
    String generateJwt(String subject);

    Boolean validateJwt(String token);

    String extractTokenSubject(String token);
}
