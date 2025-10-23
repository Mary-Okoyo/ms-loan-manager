package com.example.uhai_pos_api.Modules.Account.Repository;


import com.example.uhai_pos_api.Modules.Account.Entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepo extends JpaRepository<AccountEntity, Integer> {
    List<AccountEntity> findByIsActiveAndPosAccountIdAndIsPayment(Integer isActive, Integer posAccountId, Integer isPayment);

    List<AccountEntity> findByPosAccountIdAndPercentageNotNullAndPercentageGreaterThan(Integer posAccountId, Double percentage);
}
