package com.example.uhai_pos_api.Account.Service;

import com.example.uhai_pos_api.Account.Dto.AccountDto;
import com.example.uhai_pos_api.Account.Entity.AccountEntity;
import com.example.uhai_pos_api.Account.Model.AccountModel;
import com.example.uhai_pos_api.Account.Repository.AccountEntityRepo;
import com.example.uhai_pos_api.AccountType.Repository.PosAccountTypeRepo;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService{

    private final AccountEntityRepo accountEntityRepo;

    private final PosAccountTypeRepo posAccountTypeRepo;

    private final Utils utils;

    @Override
    public ApiResponse<List<AccountEntity>> getAllAccountByAccountTypeId(Integer accountTypeId) {
        ApiResponse<List<AccountEntity>> apiResponse=new ApiResponse<List<AccountEntity>>();
        List<AccountEntity> accountEntityList=accountEntityRepo.getAccountEntityByPosAccountTypeId(accountTypeId);
        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Accounts fetched successfully");
        apiResponse.setData(accountEntityList);
        return apiResponse;
    }

    @Override
    public ApiResponse<AccountModel> createOrUpdateAccount(AccountDto accountDto) {
        ApiResponse<AccountModel> apiResponse = new ApiResponse<>();

        if(!posAccountTypeRepo.existsById(accountDto.getAccountTypeId())){
            apiResponse.setStatusCode("1");
            apiResponse.setMessage("Account Type Id does not exist");
            apiResponse.setData(null);
            return apiResponse;
        }

        boolean exists = accountEntityRepo.existsByAccountId(accountDto.getAccountId());

        AccountEntity accountEntity = exists ? accountEntityRepo.findByAccountId(accountDto.getAccountId()) : new AccountEntity();

        if(!exists)
            accountEntity.setAccountId(accountDto.getAccountId());

        accountEntity.setAccountName(accountDto.getAccountName());
        accountEntity.setAccountEmail(accountDto.getAccountEmail());
        accountEntity.setAccountPhoneNo(accountDto.getAccountPhoneNo());
        accountEntity.setAccountLocation(accountDto.getAccountLocation());
        accountEntity.setPosAccountTypeId(accountDto.getAccountTypeId());

        AccountEntity savedEntity = accountEntityRepo.save(accountEntity);
        AccountModel accountModel = utils.entityToModelMapper(savedEntity);

        apiResponse.setStatusCode("0");
        apiResponse.setMessage(exists ? "Account updated successfully" : "Account created successfully");
        apiResponse.setData(accountModel);
        return apiResponse;

    }

    @Override
    public ApiResponse<List<AccountEntity>> getAllAccounts() {
        ApiResponse<List<AccountEntity>> apiResponse=new ApiResponse<>();
        List<AccountEntity> accountEntityList = accountEntityRepo.findAll();

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Accounts fetched successfully");
        apiResponse.setData(accountEntityList);
        return apiResponse;
    }

}
