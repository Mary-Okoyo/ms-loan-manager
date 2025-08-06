package com.example.uhai_pos_api.Security.auth.dto;

import com.example.uhai_pos_api.Security.user.model.UserModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationResponse {

    private AuthToken token;
    private UserModel user;

}
