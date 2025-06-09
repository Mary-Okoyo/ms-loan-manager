package com.example.uhai_pos_api.Product.Repository;

import com.example.uhai_pos_api.Product.Entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<ProductEntity, Integer> {
}
