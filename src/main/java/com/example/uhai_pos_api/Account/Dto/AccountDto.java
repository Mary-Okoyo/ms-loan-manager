package com.example.uhai_pos_api.Account.Dto;


import lombok.Data;

@Data
public class AccountDto {

    private Integer accountId;
    private String accountName;
    private String accountEmail;
    private String accountPhoneNo;
    private String accountLocation;
    private Integer accountTypeId;

}
