//package com.example.uhai_pos_api.security.auth.service.impl;
//
//
//import com.example.uhai_pos_api.security.auth.dto.AuthenticationRequest;
//import com.example.uhai_pos_api.security.auth.dto.AuthenticationResponse;
//import com.example.uhai_pos_api.security.auth.config.JwtUtil;
//import com.example.uhai_pos_api.security.auth.service.AuthenticationService;
//import com.example.uhai_pos_api.security.user.repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//import org.springframework.security.core.userdetails.User;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class AuthenticationServiceImpl implements AuthenticationService, UserDetailsService {
//
//    private final UserRepository userRepository;
//    private final JwtUtil jwtUtil;
//
//    @Override
//    public AuthenticationResponse authenticate(AuthenticationRequest request) {
//        var user = loadUserByUsername(request.getUsername());
//
//        var jwtToken = jwtUtil.generateToken(user);
//
//        return AuthenticationResponse.builder()
//                .accessToken(jwtToken)
//                .build();
//    }
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        var user = userRepository.findByName(username).orElseThrow(() -> new UsernameNotFoundException("Username not found"));
//
//        return User.builder()
//                .username(user.getName())
//                .password(user.getPassword())
//                .build();
//    }
//}
