package com.example.uhai_pos_api.Components.Product.Repository;

import com.example.uhai_pos_api.Components.Product.Dto.ProductInt;
import com.example.uhai_pos_api.Components.Product.Entity.ProductEntity;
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

}
