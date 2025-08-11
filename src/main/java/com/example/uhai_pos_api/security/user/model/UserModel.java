package com.example.uhai_pos_api.Security.user.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserModel {

    private Integer id;
    private String username;
    private String email;
    private String phone;
    private String companyName;
    private Integer roleId;
    private Integer isActive;
    private Integer posAccountId;

}
