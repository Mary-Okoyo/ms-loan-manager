package com.example.uhai_pos_api.Modules.Product.Repository;

import com.example.uhai_pos_api.Modules.Product.Repository.Dto.ProductInt;
import com.example.uhai_pos_api.Modules.Product.Repository.Dto.ProductSearchInt;
import com.example.uhai_pos_api.Modules.Product.Entity.ProductEntity;
import com.example.uhai_pos_api.Modules.Sales.Model.InitialSalesProducts;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepo extends JpaRepository<ProductEntity, Integer> {

    @Query("""
            SELECT
             pe.id as id,
             pe.name as name,
             pe.code as code,
             pe.image as image,
             pe.isVariant as isVariant
            FROM ProductEntity pe
            JOIN CategoryEntity ce ON pe.categoryId = ce.id
            WHERE pe.isActive = 1 AND ce.id = :categoryId
          """)
    List<ProductInt> getCategoryProducts(@Param("categoryId") Integer categoryId);

    @Query(value = """
            SELECT
                pe.id as id,
                pe.name as name,
                pe.code as code,
                pe.image as image,
                pe.isVariant as isVariant
            FROM ProductEntity pe
            WHERE pe.isActive = 1 AND pe.featured = 1 AND pe.posAccountId = :posAccountId
          """)
    Page<ProductInt> getFeaturedProducts(@Param("posAccountId") Integer posAccountId, Pageable pageable);

    @Query(
            value = """
    SELECT
        p.id AS id,
        p.name AS name,
        p.code AS code,
        p.price AS price,
        p.cost AS cost,
        p.type AS type,
        p.categoryId AS categoryId,
        c.name AS categoryName,
        p.brandId AS brandId,
        b.title AS brandTitle,
        p.taxId AS taxId,
        t.name AS taxName,
        t.rate AS taxRate,
        p.taxMethod AS taxMethod,
        p.isVariant AS isVariant,
        p.alertQuantity AS alertQuantity,
        pw.quantity AS warehouseQuantity,
        pw.price AS warehousePrice
    FROM ProductEntity p
    LEFT JOIN CategoryEntity c ON c.id = p.categoryId
    LEFT JOIN BrandEntity b ON b.id = p.brandId
    LEFT JOIN TaxEntity t ON t.id = p.taxId
    LEFT JOIN ProductWarehouseEntity pw ON pw.productId = p.id AND pw.warehouseId = :warehouseId
    WHERE p.isActive = 1
    AND p.posAccountId = :posAccountId
  """
    )
    List<InitialSalesProducts> findSalesProducts(
            @Param("posAccountId") Integer posAccountId,
            @Param("warehouseId") Integer warehouseId
    );

    @Query(
            value = """
     SELECT
        p.id AS id,
        p.name AS name,
        p.code AS code,
        p.price AS price,
        p.cost,
        p.tax_id,
        p.tax_method AS taxMethod,
        p.is_variant,
        c.name as categoryName,
        b.title as brandTitle,
        t.rate as taxRate,
        pw.qty as stockQuantity,
        pw.price as stockPrice
     FROM products p
     LEFT JOIN categories c ON p.category_id = c.id
     LEFT JOIN brands b ON p.brand_id = b.id
     LEFT JOIN taxes t ON p.tax_id = t.id
     LEFT JOIN product_warehouse pw ON p.id = pw.product_id AND pw.warehouse_id  :warehouseId
     WHERE p.is_active  1
     AND p.pos_accnt_id  :posAccountId
     AND (p.name LIKE :search OR p.code LIKE :search OR c.name LIKE :search)
    """, nativeQuery = true
    )
    List<ProductSearchInt> searchRealTimeStock(
            @Param("posAccountId") Integer posAccountId,
            @Param("warehouseId") Integer warehouseId,
            @Param("search") String search
    );

    @Query(
    value = """
        SELECT DISTINCT p FROM products p
        LEFT JOIN FETCH taxes t ON t.id = p.tax_id
        LEFT JOIN warehouses w ON w.id = p.warehouse_id
        WHERE p.id = :productId
        AND w.warehouseId = :warehouseId
    """, nativeQuery = true)
    Optional<ProductEntity> findProductWithTaxAndWarehouse(
            @Param("productId") Integer productId,
            @Param("warehouseId") Integer warehouseId
    );

}
