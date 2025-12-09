package com.pezesha.loanmanager.repository;


import com.pezesha.loanmanager.entity.GeneralLedger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface GeneralLedgerRepository extends JpaRepository<GeneralLedger, Long> {
   List<GeneralLedger> findByAccountNumber(String accountNumber);

   @Query(
      value = """
           SELECT
               gl.TransactionId,
               gl.AccountNumber,
               gl.TransactionDateTime,
               gl.Debit,
               gl.Credit,
               SUM(gl.Amount)
           FROM general_ledger gl
           WHERE gl.AccountNumber = :accountNumber
           AND gl.TransactionDateTime BETWEEN :startDateTime AND :endDateTime
           ORDER BY gl.TransactionDateTime;
      """
   , nativeQuery = true)
   List<GeneralLedger> findByAccountNumberAndTransactionDateTimeBetween(@Param("accountNumber") String accountNumber, @Param("startDateTime") LocalDateTime startDateTime, @Param("endDateTime") LocalDateTime endDateTime);
}
