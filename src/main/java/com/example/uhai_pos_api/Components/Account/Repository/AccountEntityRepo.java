package com.example.uhai_pos_api.Components.Account.Repository;

import com.example.uhai_pos_api.Components.Account.Entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountEntityRepo extends JpaRepository<AccountEntity, Integer> {
    List<AccountEntity> getAccountEntityByPosAccountTypeId(Integer posAccountTypeId);

    Boolean existsByAccountId(Integer accountId);

    AccountEntity findByAccountId(Integer accountId);
}
