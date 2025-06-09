package com.example.uhai_pos_api.Account.Repository;

import com.example.uhai_pos_api.Account.Entity.AccountEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface AccountEntityRepo extends CrudRepository<AccountEntity, Integer> {
    List<AccountEntity> getAccountEntityByPosAccountTypeId(Integer posAccountTypeId);

    Boolean existsByAccountId(Integer accountId);

    AccountEntity findByAccountId(Integer accountId);
}
