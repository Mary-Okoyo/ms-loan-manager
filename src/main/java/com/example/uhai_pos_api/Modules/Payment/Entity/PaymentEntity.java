package com.example.uhai_pos_api.Modules.Payment.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int(10)", nullable = false)
    private Integer id;

    @Column(name = "payment_reference", length = 191, nullable = false)
    private String paymentReference;

    @Column(name = "user_id", columnDefinition = "int(11)", nullable = false)
    private Integer userId;

    @Column(name = "purchase_id", columnDefinition = "int(11)")
    private Integer purchaseId;

    @Column(name = "sale_id", columnDefinition = "int(11)")
    private Integer saleId;

    @Column(name = "cash_register_id", columnDefinition = "int(11)")
    private Integer cashRegisterId;

    @Column(name = "account_id", columnDefinition = "int(11)", nullable = false)
    private Integer accountId;

    @Column(name = "payment_receiver")
    private String paymentReceiver;

    @Column(nullable = false)
    private Double amount;

    @Column(name = "used_points")
    private Double usedPoints;

    private Double change;

    @Column(name = "paying_method", length = 191, nullable = false)
    private String payingMethod;

    @Column(name = "payment_note", columnDefinition = "text")
    private String paymentNote;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer accntId;

    @Column(name = "pos_accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer posAccountId;
}
