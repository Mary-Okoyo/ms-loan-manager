package com.pezesha.loanmanager.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "chart_of_accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "accountNumber", nullable = false, length = 20)
    private String accountNumber;

    @Column(name = "account_type")
    private Integer accountType;

    @Column(name = "account_category")
    private Integer accountCategory;

    @Column(name = "account_sub_category")
    private Integer accountSubCategory;

    @Column(name = "currency")
    private Integer currency;

    @Column(name = "accountName", columnDefinition = "TEXT", nullable = false)
    private String accountName;

    @Column(name = "allowPosting")
    private Boolean allowPosting;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

}
