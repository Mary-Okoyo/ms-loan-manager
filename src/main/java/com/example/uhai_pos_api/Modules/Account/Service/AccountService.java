package com.example.uhai_pos_api.Modules.Account.Service;

import com.example.uhai_pos_api.Modules.Account.Dto.AccountDto;
import com.example.uhai_pos_api.Modules.Account.Entity.AccountEntity;
import com.example.uhai_pos_api.Modules.Account.Model.AccountModel;
import com.example.uhai_pos_api.Helper.ApiResponse;

import java.util.List;

public interface AccountService {
    ApiResponse<List<AccountEntity>> getAllAccountByAccountTypeId(Integer accountTypeId);

    ApiResponse<AccountModel> createOrUpdateAccount(AccountDto accountDto);

    ApiResponse<List<AccountEntity>> getAllAccounts();

    ApiResponse<AccountEntity> getAccount(int id);
}
