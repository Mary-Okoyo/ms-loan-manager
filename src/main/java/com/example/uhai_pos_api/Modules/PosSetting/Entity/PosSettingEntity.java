package com.example.uhai_pos_api.Modules.PosSetting.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@DynamicInsert
@DynamicUpdate
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pos_setting")
public class PosSettingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int(11)", nullable = false)
    private Integer id;

    @Column(name = "customer_id", columnDefinition = "int(11)", nullable = false)
    private Integer customerId;

    @Column(name = "warehouse_id", columnDefinition = "int(11)", nullable = false)
    private Integer warehouseId;

    @Column(name = "biller_id", columnDefinition = "int(11)", nullable = false)
    private Integer billerId;

    @Column(name = "product_number", columnDefinition = "int(11)", nullable = false)
    private Integer productNumber;

    @Column(name = "keybord_active", columnDefinition = "tinyint(1)", nullable = false)
    private Integer keybordActive;

    @Column(name = "is_table", columnDefinition = "tinyint(1) default 0", nullable = false)
    private Integer isTable;

    @Column(name = "send_sms", columnDefinition = "tinyint(1) default 0", nullable = false)
    private Integer sendSms;

    @Column(name = "stripe_public_key", length = 191)
    private String stripePublicKey;

    @Column(name = "stripe_secret_key", length = 191)
    private String stripeSecretKey;

    @Column(name = "paypal_live_api_username", length = 191)
    private String paypalLiveApiUsername;

    @Column(name = "paypal_live_api_password", length = 191)
    private String paypalLiveApiPassword;

    @Column(name = "paypal_live_api_secret", length = 191)
    private String paypalLiveApiSecret;

    @Column(name = "payment_options", columnDefinition = "text")
    private String paymentOptions;

    @Column(name = "invoice_option", length = 10)
    private String invoiceOption;

    @Column(name = "thermal_invoice_size", columnDefinition = "default 80", nullable = false)
    private String thermalInvoiceSize;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "pos_accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer posAccountId;

}
