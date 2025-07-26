package com.example.uhai_pos_api.security.auth.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class RegisterRequest {
  private String userFirstname;
  private String userLastname;
  private String userEmail;
  private String userPassword;
  private Integer userCountryCode;
  private String userPhone;
  private Integer userIdNumber;
  private Integer userHudumaNo;
  private String userUsername;
  private Integer roleId; // ID of the associated role
}
