package com.example.uhai_pos_api.Modules.Account.Repository;

import com.example.uhai_pos_api.Modules.Account.Entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountEntityRepo extends JpaRepository<AccountEntity, Integer> {
    List<AccountEntity> getAccountEntityByPosAccountTypeId(Integer posAccountTypeId);

    Boolean existsByAccountId(Integer accountId);

    AccountEntity findByAccountId(Integer accountId);
}
