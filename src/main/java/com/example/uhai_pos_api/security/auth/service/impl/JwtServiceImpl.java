package com.example.uhai_pos_api.Security.auth.service.impl;


import com.example.uhai_pos_api.Security.auth.dto.UserPrincipal;
import com.example.uhai_pos_api.Security.auth.service.JwtService;
import com.example.uhai_pos_api.Security.user.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class JwtServiceImpl implements JwtService {

    @Value("${application.security.jwt.secret-key}")
    private String secretKey;

    @Override
    public String generateJwt(UserEntity userEntity) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userEntity.getId());
        claims.put("username", userEntity.getName());
        claims.put("email", userEntity.getEmail());
        claims.put("posAccountId", userEntity.getPosAccountId());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userEntity.getName())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public Boolean validateJwt(String token) {
        try {
            Claims claims = parseToken(token);
            return !claims.getExpiration().before(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public UserPrincipal extractUserPrincipal(String token) {
        Claims claims = parseToken(token);

        if(claims == null)
            return null;

        return new UserPrincipal(
                Integer.valueOf(claims.get("userId").toString()),
                claims.getSubject(),
                Integer.valueOf(claims.get("posAccountId").toString())
        );
    }

    private SecretKey getSigningKey(){
        if (secretKey == null || secretKey.isBlank())
            throw new IllegalArgumentException("JWT secret key must be set in the application properties file");

        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    private Claims parseToken(String token){
        return Jwts
                .parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

}
