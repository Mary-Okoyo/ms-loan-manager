package com.example.uhai_pos_api.Security.auth.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserPrincipal {
    private Integer id;
    private String username;
    private Integer posAccountId;
}
