package com.example.uhai_pos_api.Modules.Tax.Repository;


import com.example.uhai_pos_api.Modules.Tax.Entity.TaxEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaxRepo extends JpaRepository<TaxEntity, Integer> {

    List<TaxEntity> findByIsActiveAndPosAccountId(Integer isActive, Integer posAccountId);

}
