package com.example.uhai_pos_api.Modules.Product.Entity;


import com.example.uhai_pos_api.Modules.Tax.Entity.TaxEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 191, nullable = false)
    private String name;

    @Column(length = 191, nullable = false)
    private String code;

    @Column(length = 191, nullable = false)
    private String type;

    @Column(name = "barcode_symbology", length = 191, nullable = false)
    private String barcodeSymbology;

    @Column(name = "brand_id")
    private Integer brandId;

    @Column(name = "category_id", nullable = false)
    private Integer categoryId;

    @Column(name = "unit_id", nullable = false)
    private Integer unitId;

    @Column(name = "purchase_unit_id", nullable = false)
    private Integer purchaseUnitId;

    @Column(name = "sale_unit_id", nullable = false)
    private Integer saleUnitId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal cost;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "wholesale_price", precision = 10, scale = 2)
    private BigDecimal wholesalePrice;

    @Column(name = "qty", precision = 10, scale = 2)
    private BigDecimal quantity;

    @Column(name = "alert_quantity", precision = 10, scale = 2)
    private BigDecimal alertQuantity;

    @Column(name = "daily_sale_objective", precision = 10, scale = 2)
    private BigDecimal dailySaleObjective;

    @Column(columnDefinition = "tinyint(4)")
    private Integer promotion;

    @Column(name = "promotion_price", length = 191)
    private String promotionPrice;

    @Column(name = "starting_date", length = 200)
    private String startingDate;

    @Column(name = "last_date")
    private LocalDate lastDate;

    @Column(name = "tax_id", insertable = false, updatable = false)
    private Integer taxId;

    @Column(name = "tax_method")
    private Integer taxMethod;

    @Column(columnDefinition = "longtext")
    private String image;

    @Column(length = 191)
    private String file;

    @Column(name = "is_embeded", columnDefinition = "TINYINT(1)")
    private Integer isEmbeded;

    @Column(name = "is_variant", columnDefinition = "TINYINT(1)")
    private Integer isVariant;

    @Column(name = "is_batch", columnDefinition = "TINYINT(1)")
    private Integer isBatch;

    @Column(name = "is_diffPrice", columnDefinition = "TINYINT(1)")
    private Integer isDiffPrice;

    @Column(name = "is_imei", columnDefinition = "TINYINT(1)")
    private Integer isImei;

    @Column(columnDefinition = "tinyint(4)")
    private Integer featured;

    @Column(name = "product_list", length = 191)
    private String productList;

    @Column(name = "variant_list", length = 191)
    private String variantList;

    @Column(name = "qty_list", length = 191)
    private String qtyList;

    @Column(name = "price_list", length = 191)
    private String priceList;

    @Column(name = "product_details", columnDefinition = "text")
    private String productDetails;

    @Column(name = "variant_option", columnDefinition = "text")
    private String variantOption;

    @Column(name = "variant_value", columnDefinition = "text")
    private String variantValue;

    @Column(name = "is_active", columnDefinition = "TINYINT(1)")
    private Integer isActive;

    @Column(name = "is_sync_disable", columnDefinition = "tinyint(4)")
    private Integer isSyncDisable;

    @Column(name = "woocommerce_product_id")
    private Integer woocommerceProductId;

    @Column(name = "woocommerce_media_id")
    private Integer woocommerceMediaId;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "pos_accnt_id", nullable = false)
    private Integer posAccountId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tax_id")
    private TaxEntity taxEntity;
}
