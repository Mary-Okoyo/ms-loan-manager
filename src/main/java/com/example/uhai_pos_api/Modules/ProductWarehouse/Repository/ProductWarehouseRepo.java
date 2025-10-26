package com.example.uhai_pos_api.Modules.ProductWarehouse.Repository;


import com.example.uhai_pos_api.Modules.ProductWarehouse.Entity.ProductWarehouseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProductWarehouseRepo  extends JpaRepository<ProductWarehouseEntity, Integer> {
    Optional<ProductWarehouseEntity> findFirstByProductIdAndWarehouseId(Integer productId, Integer warehouseId);

    Optional<ProductWarehouseEntity> findFirstByProductIdOrderByIdDesc(Integer productId);
}