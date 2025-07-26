//package com.example.uhai_pos_api.security.auth.controller;
//
//
//import com.example.uhai_pos_api.security.auth.dto.AuthenticationRequest;
//import com.example.uhai_pos_api.security.auth.dto.AuthenticationResponse;
//import com.example.uhai_pos_api.security.auth.service.AuthenticationService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@CrossOrigin(origins = "*")
//@RequestMapping("/user")
//@RequiredArgsConstructor
//public class AuthenticationController {
//
//  private final AuthenticationService service;
//
////  @PostMapping("/register")
////  public ResponseEntity<AuthenticationResponse> register(
////      @RequestBody RegisterRequest request
////  ) {
////    return ResponseEntity.ok(service.register(request));
////  }
//
//  @PostMapping("/login")
//  public ResponseEntity<AuthenticationResponse> authenticate(
//      @RequestBody AuthenticationRequest request
//  ) {
//    return ResponseEntity.ok(service.authenticate(request));
//  }
//
////  @PostMapping("/refresh-token")
////  public void refreshToken(
////      HttpServletRequest request,
////      HttpServletResponse response
////  ) throws IOException {
////    service.refreshToken(request, response);
////  }
//
//}
