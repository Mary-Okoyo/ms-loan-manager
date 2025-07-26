//package com.example.uhai_pos_api.security.auth.config;
//
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//import javax.crypto.SecretKey;
//import java.time.Instant;
//import java.time.temporal.ChronoUnit;
//import java.util.Date;
//import java.util.Optional;
//
//@Component
//@RequiredArgsConstructor
//public class JwtUtil {
//
//    @Value("${application.security.jwt.secret-key}")
//    private String secretKey;
//
//    public String generateToken(UserDetails userDetails) {
//        return Jwts.builder()
//                .setSubject(userDetails.getUsername())
//                .setIssuedAt(new Date(System.currentTimeMillis()))
//                .setExpiration(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)))
//                .signWith(getSigningKey())
//                .compact();
//    }
//
//    public String extractTokenSubject(String token) {
//        return parseToken(token).getSubject();
//    }
//
//    private SecretKey getSigningKey(){
//        return Optional.ofNullable(secretKey)
//                .map(String::getBytes)
//                .map(Keys::hmacShaKeyFor)
//                .orElseThrow(() -> new IllegalArgumentException("application.security.jwt.secret-key must be configured in the application properties file"));
//    }
//
//    private Claims parseToken(String token){
//        return Jwts
//                .parserBuilder()
//                .setSigningKey(getSigningKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//
//    public boolean validateToken(String token, UserDetails userDetails) {
//        String username = extractTokenSubject(token);
//        return username.equals(userDetails.getUsername()) && parseToken(token).getExpiration().before(new Date());
//    }
//
//}
