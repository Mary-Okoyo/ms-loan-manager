package com.example.uhai_pos_api.Components.AccountType.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pos_account_type")
public class PosAccountTypeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "pos_account_type_name", nullable = false)
    private String name;

    @Column(name = "pos_account_type_short_desc", nullable = false)
    private String shortDescription;

    @Column(name = "pos_account_type_created_by", nullable = false)
    private String createdBy;
}
