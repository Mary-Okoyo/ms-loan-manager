package com.example.uhai_pos_api.Modules.PosAccount.Service;

import com.example.uhai_pos_api.Modules.PosAccount.Dto.PosAccountDto;
import com.example.uhai_pos_api.Modules.PosAccount.Entity.PosAccountEntity;
import com.example.uhai_pos_api.Modules.PosAccount.Model.PosAccountModel;
import com.example.uhai_pos_api.Helper.ApiResponse;

import java.util.List;

public interface PosAccountService {
    ApiResponse<List<PosAccountEntity>> getAllAccountByAccountTypeId(Integer accountTypeId);

    ApiResponse<PosAccountModel> createOrUpdateAccount(PosAccountDto posAccountDto);

    ApiResponse<List<PosAccountEntity>> getAllAccounts();

    ApiResponse<PosAccountEntity> getAccount(int id);
}
