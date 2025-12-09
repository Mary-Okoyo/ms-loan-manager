package com.pezesha.loanmanager.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "bank_ledger_entries")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BankLedgerEntry {

    @Id
    @Column(name = "TransactionId")
    private Integer transactionId;

    @Column(name = "DocumentNumber", nullable = false, length = 50)
    private String documentNumber;

    @Column(name = "ExternalDocumentNumber", nullable = false, length = 50)
    private String externalDocumentNumber;

    @Column(name = "AccountNumber", nullable = false, length = 50)
    private String accountNumber;

    @Column(name = "TransactionDateTime", nullable = false)
    private LocalDateTime transactionDateTime;

    @Column(name = "TransactionType", nullable = false, length = 50)
    private String transactionType;

    @Column(name = "Description", columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(name = "Debit", nullable = false)
    private Double debit;

    @Column(name = "Credit", nullable = false)
    private Double credit;

    @Column(name = "Amount", nullable = false)
    private Double amount;

}
