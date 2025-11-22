package com.example.uhai_pos_api.Modules.ProductSales.Repository;


import com.example.uhai_pos_api.Modules.ProductSales.Entity.ProductSalesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductSalesRepo extends JpaRepository<ProductSalesEntity, Integer> {
}
