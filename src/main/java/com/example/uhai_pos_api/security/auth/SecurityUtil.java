package com.example.uhai_pos_api.Security.auth;


import com.example.uhai_pos_api.Security.auth.dto.UserPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {

    public Integer getAuthId() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return null;

        Object principalObj = auth.getPrincipal();
        if (principalObj instanceof UserPrincipal principal) {
            return principal.getId();
        }

        return null;
    }

    public String getAuthUsername() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return null;

        Object principalObj = auth.getPrincipal();
        if (principalObj instanceof UserPrincipal principal) {
            return principal.getUsername();
        }

        return null;
    }

    public Integer getAuthPosAccountId() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return null;

        Object principalObj = auth.getPrincipal();
        if (principalObj instanceof UserPrincipal principal) {
            return principal.getPosAccountId();
        }

        return null;
    }

}
