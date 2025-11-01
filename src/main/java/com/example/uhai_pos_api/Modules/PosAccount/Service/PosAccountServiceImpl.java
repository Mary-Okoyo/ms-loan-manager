package com.example.uhai_pos_api.Modules.PosAccount.Service;

import com.example.uhai_pos_api.Modules.PosAccount.Dto.PosAccountDto;
import com.example.uhai_pos_api.Modules.PosAccount.Entity.PosAccountEntity;
import com.example.uhai_pos_api.Modules.PosAccount.Model.PosAccountModel;
import com.example.uhai_pos_api.Modules.PosAccount.Repository.PosAccountRepo;
import com.example.uhai_pos_api.Modules.PosAccountType.Repository.PosAccountTypeRepo;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class PosAccountServiceImpl implements PosAccountService {

    private final PosAccountRepo posAccountRepo;

    private final PosAccountTypeRepo posAccountTypeRepo;

    private final Utils utils;

    @Override
    public ApiResponse<List<PosAccountEntity>> getAllAccountByAccountTypeId(Integer accountTypeId) {
        ApiResponse<List<PosAccountEntity>> apiResponse=new ApiResponse<>();
        List<PosAccountEntity> posAccountEntityList = posAccountRepo.getAccountEntityByPosAccountTypeId(accountTypeId);

        if(posAccountEntityList.isEmpty())
            throw new NoSuchElementException("Pos Accounts not found under Type Id " + accountTypeId);

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Pos Accounts fetched successfully");
        apiResponse.setData(posAccountEntityList);
        return apiResponse;
    }

    @Override
    public ApiResponse<PosAccountModel> createOrUpdateAccount(PosAccountDto posAccountDto) {
        ApiResponse<PosAccountModel> apiResponse = new ApiResponse<>();

        if(!posAccountTypeRepo.existsById(posAccountDto.getAccountTypeId()))
            throw new NoSuchElementException("Pos Account Type Id does not exist");

        boolean exists = posAccountRepo.existsByAccountId(posAccountDto.getAccountId());

        PosAccountEntity posAccountEntity = exists ? posAccountRepo.findByAccountId(posAccountDto.getAccountId()) : new PosAccountEntity();

        if(!exists)
            posAccountEntity.setAccountId(posAccountDto.getAccountId());

        posAccountEntity.setAccountName(posAccountDto.getAccountName());
        posAccountEntity.setAccountEmail(posAccountDto.getAccountEmail());
        posAccountEntity.setAccountPhoneNo(posAccountDto.getAccountPhoneNo());
        posAccountEntity.setAccountLocation(posAccountDto.getAccountLocation());
        posAccountEntity.setPosAccountTypeId(posAccountDto.getAccountTypeId());

        PosAccountEntity savedEntity = posAccountRepo.save(posAccountEntity);
        PosAccountModel posAccountModel = utils.entityToModelMapper(savedEntity);

        apiResponse.setStatusCode("0");
        apiResponse.setMessage(exists ? "Pos Account updated successfully" : "Pos Account created successfully");
        apiResponse.setData(posAccountModel);
        return apiResponse;

    }

    @Override
    public ApiResponse<List<PosAccountEntity>> getAllAccounts() {
        ApiResponse<List<PosAccountEntity>> apiResponse=new ApiResponse<>();
        List<PosAccountEntity> posAccountEntityList = posAccountRepo.findAll();

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Pos Accounts fetched successfully");
        apiResponse.setData(posAccountEntityList);
        return apiResponse;
    }

    @Override
    public ApiResponse<PosAccountEntity> getAccount(int id) {
        ApiResponse<PosAccountEntity> apiResponse=new ApiResponse<>();
        PosAccountEntity entity = posAccountRepo.findByAccountId(id);

        if(entity == null)
            throw new NoSuchElementException("Pos Account not found");

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Pos Accounts fetched successfully");
        apiResponse.setData(entity);
        return apiResponse;
    }

}
