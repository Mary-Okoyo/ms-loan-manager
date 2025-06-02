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

    private AccountEntityRepo accountEntityRepo;

    private PosAccountTypeRepo posAccountTypeRepo;

    private Utils utils;

    @Override
    public ApiResponse getAllAccountByAccountTypeId(long accountTypeId) {
        ApiResponse apiResponse=new ApiResponse();
        List<AccountEntity> accountEntityList=accountEntityRepo.getAccountEntityByPosAccountTypeId(accountTypeId);
        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Accounts fetched successfully");
        apiResponse.setData(accountEntityList);
        return apiResponse;
    }

    @Override
    public ApiResponse createAccount(AccountDto accountDto) {
        ApiResponse apiResponse=new ApiResponse();

        if(accountEntityRepo.existsByAccountId(accountDto.getAccountId())){
            apiResponse.setStatusCode("1");
            apiResponse.setMessage("Account already exists");
            return apiResponse;
        }

        if(!posAccountTypeRepo.existsById(accountDto.getAccountTypeId())){
            apiResponse.setStatusCode("1");
            apiResponse.setMessage("Account Type Id does not exist");
            return apiResponse;
        }

        AccountEntity accountEntity = new AccountEntity();
        accountEntity.setAccountId(accountDto.getAccountId());
        accountEntity.setAccountName(accountDto.getAccountName());
        accountEntity.setAccountEmail(accountDto.getAccountEmail());
        accountEntity.setAccountPhoneNo(accountDto.getAccountPhoneNo());
        accountEntity.setAccountLocation(accountDto.getAccountLocation());
        accountEntity.setPosAccountTypeId(accountDto.getAccountTypeId());

        AccountEntity savedEntity = accountEntityRepo.save(accountEntity);
        AccountModel accountModel = utils.entityToModelMapper(savedEntity);

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Account created successfully");
        apiResponse.setData(accountModel);
        return apiResponse;
    }
}
