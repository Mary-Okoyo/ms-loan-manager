package com.example.uhai_pos_api.Components.Account.Dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountDto {
    @NotNull(message = "Account Id is required")
    private Integer accountId;

    @NotBlank(message = "Account name is required")
    private String accountName;

    private String accountEmail;

    private String accountPhoneNo;

    private String accountLocation;

    @NotNull(message = "Account Type Id is required")
    private Integer accountTypeId;

}
