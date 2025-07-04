package com.example.uhai_pos_api.security.role.dto;


import com.example.uhai_pos_api.common.Status;
import lombok.Data;
import java.util.HashSet;
import java.util.Set;

@Data
public class RoleDTO {
    private String roleName;
    private String roleShortDesc;
    private String roleDescription;
    private Status roleStatus;
    private Set<Integer> permissionIds = new HashSet<>();
}
