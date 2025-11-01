package com.example.uhai_pos_api.Modules.PosAccount.Repository;

import com.example.uhai_pos_api.Modules.PosAccount.Entity.PosAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PosAccountRepo extends JpaRepository<PosAccountEntity, Integer> {
    List<PosAccountEntity> getAccountEntityByPosAccountTypeId(Integer posAccountTypeId);

    Boolean existsByAccountId(Integer accountId);

    PosAccountEntity findByAccountId(Integer accountId);
}
