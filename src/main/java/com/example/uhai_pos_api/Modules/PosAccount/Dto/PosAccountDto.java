package com.example.uhai_pos_api.Modules.PosAccount.Dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PosAccountDto {
    @NotNull(message = "Account Id is required")
    @Min(value = 1, message = "Account Id must be greater than 0")
    private Integer accountId;

    @NotBlank(message = "Account name is required")
    private String accountName;

    @Email(message = "Please enter a valid email address")
    private String accountEmail;

    private String accountPhoneNo;

    private String accountLocation;

    @NotNull(message = "Account Type Id is required")
    @Min(value = 1, message = "Account Type Id must be greater than 0")
    private Integer accountTypeId;

}
