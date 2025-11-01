package com.example.uhai_pos_api.Modules.PosAccount.Model;


import lombok.Data;

@Data
public class PosAccountModel {

    private Integer accountId;
    private String accountName;
    private String accountEmail;
    private String accountPhoneNo;
    private String accountLocation;
    private Integer accountTypeId;

}
