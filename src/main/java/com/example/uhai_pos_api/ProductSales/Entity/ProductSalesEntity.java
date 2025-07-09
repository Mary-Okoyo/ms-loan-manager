package com.example.uhai_pos_api.ProductSales.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "product_sales")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductSalesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "sale_id", nullable = false)
    private Integer saleId;

    @Column(name = "product_id", nullable = false)
    private Integer productId;

    @Column(name = "product_batch_id")
    private Integer productBatchId;

    @Column(name = "variant_id")
    private Integer variantId;

    @Column(name = "imei_number", columnDefinition = "TEXT")
    private String imeiNumber;

    @Column(name = "qty", nullable = false, precision = 10, scale = 2)
    private BigDecimal quantity;

    @Column(name = "return_qty", nullable = false, precision = 10, scale = 2,columnDefinition = "TINYINT(1) DEFAULT 0")
    private BigDecimal returnQuantity = BigDecimal.ZERO;

    @Column(name = "sale_unit_id", nullable = false)
    private Integer saleUnitId;

    @Column(name = "net_unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal netUnitPrice;

    @Column(name = "discount", nullable = false, precision = 10, scale = 2)
    private BigDecimal discount;

    @Column(name = "tax_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal taxRate;

    @Column(name = "tax", nullable = false, precision = 10, scale = 2)
    private BigDecimal tax;

    @Column(name = "total", nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "is_delivered", columnDefinition = "TINYINT(1) DEFAULT 0")
    private Integer isDelivered;

    @Column(name = "is_packing", columnDefinition = "TINYINT(1) DEFAULT 0")
    private Integer isPacking;

    @Column(name = "pos_accnt_id", nullable = false)
    private Integer posAccountId = 1;

    @Column(name = "buying_cost", precision = 10, scale = 2)
    private BigDecimal buyingCost;
}
