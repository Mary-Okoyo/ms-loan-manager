//package com.example.uhai_pos_api.authentication;
//
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
//import org.springframework.security.config.web.server.ServerHttpSecurity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.server.SecurityWebFilterChain;
//
////@EnableWebFluxSecurity
////@Configuration
//public class SecurityConfig {
//    private static final String[] PUBLIC = {"/api/v1/token","/actuator","/actuator/**","/api/v1/token2"};
//    private final TokenSecurityContextRepository securityContextRepository;
//    public SecurityConfig(TokenSecurityContextRepository securityContextRepository) {
//        this.securityContextRepository = securityContextRepository;
//    }
//    //@Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//    //@Bean
//    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
//        return http
//                .csrf(ServerHttpSecurity.CsrfSpec::disable)
//                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
//                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
//                .securityContextRepository(securityContextRepository)
//                .authorizeExchange(authorizeExchangeSpec -> authorizeExchangeSpec
//                        .pathMatchers(PUBLIC)
//                        .permitAll()
//                        .anyExchange().authenticated())
//                .build();
//    }
//}