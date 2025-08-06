package com.example.uhai_pos_api.Components.CustomerType.Repository;


import com.example.uhai_pos_api.Components.CustomerType.Entity.CustomerTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerTypeRepo extends JpaRepository<CustomerTypeEntity, Integer> {
   List<CustomerTypeEntity> getByAccountType(Integer accountTypeId);
}
