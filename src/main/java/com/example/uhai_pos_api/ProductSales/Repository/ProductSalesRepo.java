package com.example.uhai_pos_api.ProductSales.Repository;

import com.example.uhai_pos_api.Product.Entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductSalesRepo extends JpaRepository<ProductEntity, Integer> {
}
