package com.pezesha.loanmanager.service;

import com.pezesha.loanmanager.common.WsResponse;
import com.pezesha.loanmanager.dto.request.AccountHistoryRequest;
import com.pezesha.loanmanager.dto.request.NewAccountRequest;

public interface AccountService {
    WsResponse create(NewAccountRequest newAccountRequest);

    WsResponse delete(String accountNumber);

    WsResponse fetchAccountHistory(AccountHistoryRequest accountHistoryRequest);
}
