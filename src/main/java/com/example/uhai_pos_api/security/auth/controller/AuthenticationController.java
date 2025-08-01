package com.example.uhai_pos_api.Security.auth.controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Security.auth.dto.AuthenticationRequest;
import com.example.uhai_pos_api.Security.auth.dto.AuthenticationResponse;
import com.example.uhai_pos_api.Security.auth.dto.RegisterRequest;
import com.example.uhai_pos_api.Security.auth.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {

  private final AuthenticationService service;

  @PostMapping("/register")
  public ResponseEntity<ApiResponse> register(
      @RequestBody RegisterRequest request
  ) {
     return new ResponseEntity<>(service.register(request), HttpStatus.CREATED);
  }

  @PostMapping("/login")
  public ResponseEntity<ApiResponse> authenticate(
      @RequestBody AuthenticationRequest request
  ) {
    return ResponseEntity.ok(service.authenticate(request));
  }

}
