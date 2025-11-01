package com.example.uhai_pos_api.Modules.PosAccount.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pos_account")
public class PosAccountEntity {

    @Id
    @Column(name = "ACCNT_ID")
    private Integer accountId;

    @Column(name = "ACCNT_NAME", nullable = false)
    private String accountName;

    @Column(name = "ACCNT_EMAIL", nullable = false)
    private String accountEmail;

    @Column(name = "ACCNT_PHONO_NO", nullable = false)
    private String accountPhoneNo;

    @Column(name = "ACCNT_LOCATION", nullable = false)
    private String accountLocation;

    @Column(name = "pos_account_type_id", nullable = false)
    private Integer posAccountTypeId;

}
