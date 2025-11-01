package com.example.uhai_pos_api.Modules.Biller.Repository;


import com.example.uhai_pos_api.Modules.Biller.Entity.BillerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BillerRepo extends JpaRepository<BillerEntity, Integer> {

    List<BillerEntity> findByIsActiveAndPosAccountId(Integer isActive, Integer posAccountId);

}
