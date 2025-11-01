package com.example.uhai_pos_api.Modules.PosAccountType.Service;

import com.example.uhai_pos_api.Modules.PosAccountType.Entity.PosAccountTypeEntity;
import com.example.uhai_pos_api.Modules.PosAccountType.Repository.PosAccountTypeRepo;
import com.example.uhai_pos_api.Helper.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PosAccountTypeServiceImpl implements PosAccountTypeService{
    @Autowired
    private PosAccountTypeRepo posAccountTypeRepo;
    @Override
    public ApiResponse getAllAccountTypes() {
        ApiResponse apiResponse = new ApiResponse();
        List<PosAccountTypeEntity> posAccountTypeEntity=posAccountTypeRepo.findAll();
        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Pos account types fetched successfully");
        apiResponse.setData(posAccountTypeEntity);
        return apiResponse;
    }
}
