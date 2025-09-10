package com.example.uhai_pos_api.Modules.Account.Service;

import com.example.uhai_pos_api.Modules.Account.Dto.AccountDto;
import com.example.uhai_pos_api.Modules.Account.Entity.AccountEntity;
import com.example.uhai_pos_api.Modules.Account.Model.AccountModel;
import com.example.uhai_pos_api.Modules.Account.Repository.AccountEntityRepo;
import com.example.uhai_pos_api.Modules.AccountType.Repository.PosAccountTypeRepo;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService{

    private final AccountEntityRepo accountEntityRepo;

    private final PosAccountTypeRepo posAccountTypeRepo;

    private final Utils utils;

    @Override
    public ApiResponse<List<AccountEntity>> getAllAccountByAccountTypeId(Integer accountTypeId) {
        ApiResponse<List<AccountEntity>> apiResponse=new ApiResponse<>();
        List<AccountEntity> accountEntityList=accountEntityRepo.getAccountEntityByPosAccountTypeId(accountTypeId);

        if(accountEntityList.isEmpty())
            throw new NoSuchElementException("Pos Accounts not found under Type Id " + accountTypeId);

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Pos Accounts fetched successfully");
        apiResponse.setData(accountEntityList);
        return apiResponse;
    }

    @Override
    public ApiResponse<AccountModel> createOrUpdateAccount(AccountDto accountDto) {
        ApiResponse<AccountModel> apiResponse = new ApiResponse<>();

        if(!posAccountTypeRepo.existsById(accountDto.getAccountTypeId()))
            throw new NoSuchElementException("Pos Account Type Id does not exist");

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
        apiResponse.setMessage(exists ? "Pos Account updated successfully" : "Pos Account created successfully");
        apiResponse.setData(accountModel);
        return apiResponse;

    }

    @Override
    public ApiResponse<List<AccountEntity>> getAllAccounts() {
        ApiResponse<List<AccountEntity>> apiResponse=new ApiResponse<>();
        List<AccountEntity> accountEntityList = accountEntityRepo.findAll();

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Pos Accounts fetched successfully");
        apiResponse.setData(accountEntityList);
        return apiResponse;
    }

    @Override
    public ApiResponse<AccountEntity> getAccount(int id) {
        ApiResponse<AccountEntity> apiResponse=new ApiResponse<>();
        AccountEntity entity = accountEntityRepo.findByAccountId(id);

        if(entity == null)
            throw new NoSuchElementException("Pos Account not found");

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Pos Accounts fetched successfully");
        apiResponse.setData(entity);
        return apiResponse;
    }

}
