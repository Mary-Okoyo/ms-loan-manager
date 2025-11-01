package com.example.uhai_pos_api.Modules.Product.Repository;

import com.example.uhai_pos_api.Modules.Product.Dto.ProductInt;
import com.example.uhai_pos_api.Modules.Product.Entity.ProductEntity;
import com.example.uhai_pos_api.Modules.Sales.Model.SalesInitProducts;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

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
    List<SalesInitProducts> findSalesProducts(
            @Param("posAccountId") Integer posAccountId,
            @Param("warehouseId") Integer warehouseId
    );

}
