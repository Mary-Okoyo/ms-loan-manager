package com.example.uhai_pos_api.Modules.Warehouse.Repository;


import com.example.uhai_pos_api.Modules.Warehouse.Entity.WarehouseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WarehouseRepo extends JpaRepository<WarehouseEntity, Integer> {

    List<WarehouseEntity> findByIsActiveAndPosAccountId(Integer isActive, Integer posAccountId);

}
