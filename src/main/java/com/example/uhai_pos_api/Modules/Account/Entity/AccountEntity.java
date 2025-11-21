package com.example.uhai_pos_api.Modules.Account.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "accounts")
public class AccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int(10)", nullable = false)
    private Integer id;

    @Column(length = 191, nullable = false)
    private String name;

    @Column(name = "initial_balance")
    private Double initialBalance;

    @Column(name = "total_balance", nullable = false)
    private Double totalBalance;

    @Column(columnDefinition = "text")
    private String note;

    @Column(name = "is_default", columnDefinition = "tinyint(1)")
    private Integer isDefault;

    @Column(name = "is_active", columnDefinition = "tinyint(1)", nullable = false)
    private Integer isActive;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    private String code;

    @Column(columnDefinition = "default 'Bank Account'", nullable = false)
    private String type;

    @Column(columnDefinition = "int(11)")
    private Integer parentAccountId;

    @Column(name = "is_payment", columnDefinition = "tinyint(1) default 1")
    private Integer isPayment;

    @Column(name = "pos_accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer posAccountId;

    @Column(name = "account_no")
    private String accountNo;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal balance = BigDecimal.valueOf(0.00);

    @Column(name = "short_descp")
    private String shortDescription;

    @Column(precision = 5, scale = 2)
    private BigDecimal percentage;

}
