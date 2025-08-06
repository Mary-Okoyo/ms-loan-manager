package com.example.uhai_pos_api.Components.Account.Model;


import lombok.Data;

@Data
public class AccountModel {

    private Integer accountId;
    private String accountName;
    private String accountEmail;
    private String accountPhoneNo;
    private String accountLocation;
    private Integer accountTypeId;

}
