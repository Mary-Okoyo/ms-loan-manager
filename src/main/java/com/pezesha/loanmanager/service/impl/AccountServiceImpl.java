package com.pezesha.loanmanager.service.impl;


import com.pezesha.loanmanager.common.WsResponse;
import com.pezesha.loanmanager.dto.request.AccountHistoryRequest;
import com.pezesha.loanmanager.dto.request.NewAccountRequest;
import com.pezesha.loanmanager.entity.Account;
import com.pezesha.loanmanager.entity.GeneralLedger;
import com.pezesha.loanmanager.repository.AccountRepository;
import com.pezesha.loanmanager.repository.GeneralLedgerRepository;
import com.pezesha.loanmanager.service.AccountService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final GeneralLedgerRepository generalLedgerRepository;

    @Override
    public WsResponse create(NewAccountRequest newAccountRequest) {
        if(accountRepository.existsByAccountNumberOrAccountName(newAccountRequest.getAccountNumber(), newAccountRequest.getAccountName()))
            throw new DataIntegrityViolationException("G/L Account Name or Account Number already exists");

        Account entity = Account.builder()
                .accountNumber(newAccountRequest.getAccountNumber())
                .accountName(newAccountRequest.getAccountName())
                .accountType(newAccountRequest.getAccountType())
                .accountCategory(newAccountRequest.getAccountCategory())
                .accountSubCategory(newAccountRequest.getAccountSubCategory())
                .createdAt(LocalDateTime.now())
                .build();

        accountRepository.save(entity);

        return new WsResponse().setApiResponse("200", "G/L Account created", "New G/L Account created successfully", null);
    }

    @Override
    public WsResponse delete(String accountNumber) {
        Account accountFromDb = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new EntityNotFoundException("G/L Account not found"));

        List<GeneralLedger> ledgerEntries = generalLedgerRepository.findByAccountNumber(accountNumber);

        if(!ledgerEntries.isEmpty()) {
            return new WsResponse().setApiResponse("200", "G/L Account not deleted", "The are some posted entries in the general ledger with this account and thus cannot be deleted.", null);
        } else {
            accountRepository.delete(accountFromDb);
            return new WsResponse().setApiResponse("200", "G/L Account deleted", "G/L account deleted successfully", null);
        }
    }

    @Override
    public WsResponse fetchAccountHistory(AccountHistoryRequest accountHistoryRequest) {

        LocalDateTime startDateTime = accountHistoryRequest.getStartDateTime() != null ? accountHistoryRequest.getStartDateTime() : LocalDateTime.now();
        LocalDateTime endDateTime = accountHistoryRequest.getEndDateTime() != null ? accountHistoryRequest.getEndDateTime() : LocalDateTime.now();

        List<GeneralLedger> glEntries = generalLedgerRepository.findByAccountNumberAndTransactionDateTimeBetween(
                accountHistoryRequest.getAccountNumber(),
                startDateTime,
                endDateTime
        );

        return new WsResponse().setApiResponse("200", "G/L Account History", "G/L account history fetched successfully", glEntries);
    }


}