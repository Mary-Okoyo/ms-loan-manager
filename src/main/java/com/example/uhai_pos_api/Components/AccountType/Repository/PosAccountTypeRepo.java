package com.example.uhai_pos_api.Components.AccountType.Repository;


import com.example.uhai_pos_api.Components.AccountType.Entity.PosAccountTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PosAccountTypeRepo extends JpaRepository<PosAccountTypeEntity, Integer> {
   boolean existsById(Integer id);
}
