package com.pezesha.loanmanager.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewAccountRequest {
    @NotBlank(message = "Account Number is required")
    private String accountNumber;

    @NotNull(message = "Account Type is required")
    private Integer accountType;

    @NotNull(message = "Account Category is required")
    private Integer accountCategory;

    @NotNull(message = "Account Sub Category is required")
    private Integer accountSubCategory;

    @NotNull(message = "Currency is required")
    private Integer currency;

    @NotBlank(message = "Account Name is required")
    private String accountName;
}
