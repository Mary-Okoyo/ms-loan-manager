package com.example.uhai_pos_api.Modules.ProductWarehouse.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "product_warehouse")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductWarehouseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int(10)", nullable = false)
    private Integer id;

    @Column(name = "product_id", columnDefinition = "varchar(191)", nullable = false)
    private Integer productId;

    @Column(name = "product_batch_id", columnDefinition = "int(11)")
    private Integer productBatchId;

    @Column(name = "variant_id", columnDefinition = "int(11)")
    private Integer variantId;

    @Column(name = "imei_number", columnDefinition = "text")
    private String imeiNumber;

    @Column(name = "warehouse_id", columnDefinition = "int(11)")
    private Integer warehouseId;

    @Column(name = "qty", nullable = false)
    private Double quantity;

    private Double price;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "pos_accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer posAccountId;
    
}
