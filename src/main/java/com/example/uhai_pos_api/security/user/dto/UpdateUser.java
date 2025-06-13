package com.example.uhai_pos_api.security.user.dto;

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
public class UpdateUser {
  private String userFirstname;
  private String userLastname;
  private String userEmail;
  private Integer userCountryCode;
  private String userPhone;
  private Integer userIdNumber;
  private Integer userHudumaNo;
  private String userUsername;
  private Integer roleId;
}
