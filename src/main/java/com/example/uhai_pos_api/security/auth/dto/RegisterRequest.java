package com.example.uhai_pos_api.Security.auth.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

  @NotBlank(message = "Username is required")
  private String username;

  @NotBlank(message = "Email address is required")
  @Email(message = "Please enter a valid email address")
  private String email;

  @NotBlank(message = "Password is required")
  private String password;

  @NotBlank(message = "Phone number is required")
  private String phone;

  @NotBlank(message = "Company name is required")
  private String companyName;

  @NotBlank(message = "Role is required")
  @Min(value = 1, message = "Role Id must be greater than 0")
  private Integer roleId;

  @NotNull(message = "Pos Account Id is required")
  @Min(value = 1, message = "Pos Account Id must be greater than 0")
  private int posAccountId;

}
