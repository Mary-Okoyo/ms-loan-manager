package com.example.uhai_pos_api.Security.user.service;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Security.auth.dto.AuthenticationRequest;
import com.example.uhai_pos_api.Security.auth.dto.RegisterRequest;

public interface UserService {
    ApiResponse activate(Integer id);

    ApiResponse fetchUsers(int posAccountId);
}
