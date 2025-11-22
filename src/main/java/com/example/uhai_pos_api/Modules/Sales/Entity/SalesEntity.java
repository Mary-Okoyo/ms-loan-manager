package com.example.uhai_pos_api.Modules.Sales.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sales")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SalesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "reference_no", length = 191, nullable = false)
    private String referenceNo;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "cash_register_id")
    private Integer cashRegisterId;

    @Column(name = "table_id")
    private Integer tableId;

    @Column(name = "queue")
    private Integer queue;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Column(name = "warehouse_id", nullable = false)
    private Integer warehouseId;

    @Column(name = "biller_id")
    private Integer billerId;

    @Column(name = "item", nullable = false)
    private Integer item;

    @Column(name = "total_qty", precision = 15, scale = 2, nullable = false)
    private BigDecimal totalQuantity;

    @Column(name = "total_discount", precision = 15, scale = 2, nullable = false)
    private BigDecimal totalDiscount;

    @Column(name = "total_tax", precision = 15, scale = 2, nullable = false)
    private BigDecimal totalTax;

    @Column(name = "total_price", precision = 15, scale = 2, nullable = false)
    private BigDecimal totalPrice;

    @Column(name = "grand_total", precision = 15, scale = 2, nullable = false)
    private BigDecimal grandTotal;

    @Column(name = "currency_id")
    private Integer currencyId;

    @Column(name = "exchange_rate", precision = 15, scale = 2)
    private BigDecimal exchangeRate;

    @Column(name = "order_tax_rate", precision = 15, scale = 2)
    private BigDecimal orderTaxRate;

    @Column(name = "order_tax", precision = 15, scale = 2)
    private BigDecimal orderTax;

    @Column(name = "order_discount_type", length = 191)
    private String orderDiscountType;

    @Column(name = "order_discount_value", precision = 15, scale = 2)
    private BigDecimal orderDiscountValue;

    @Column(name = "order_discount", precision = 15, scale = 2)
    private BigDecimal orderDiscount;

    @Column(name = "coupon_id")
    private Integer couponId;

    @Column(name = "coupon_discount", precision = 15, scale = 2)
    private BigDecimal couponDiscount;

    @Column(name = "shipping_cost", precision = 15, scale = 2)
    private BigDecimal shippingCost;

    @Column(name = "sale_status", nullable = false)
    private Integer saleStatus;

    @Column(name = "payment_status", nullable = false)
    private Integer paymentStatus;

    @Column(name = "document", length = 191)
    private String document;

    @Column(name = "paid_amount", precision = 15, scale = 2, nullable = false)
    private BigDecimal paidAmount;

    @Column(name = "sale_note", columnDefinition = "TEXT")
    private String saleNote;

    @Column(name = "staff_note", columnDefinition = "TEXT")
    private String staffNote;

    @Column(name = "woocommerce_order_id")
    private Integer woocommerceOrderId;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "pos_accnt_id", nullable = false)
    private Integer posAccountId = 1;

    @Column(name = "payment_method")
    private String paymentMethod;

    @Column(name = "posted", columnDefinition = "TINYINT(1) DEFAULT 0")
    private Integer posted;

}
