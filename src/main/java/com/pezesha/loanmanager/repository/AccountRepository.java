package com.pezesha.loanmanager.repository;

import com.pezesha.loanmanager.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByAccountNumberOrAccountName(String accountNumber, String accountName);

    Optional<Account> findByAccountNumber(String accountNumber);
}
