package com.example.uhai_pos_api.Components.CustomerType.Service;

import com.example.uhai_pos_api.Components.CustomerType.Repository.CustomerTypeRepo;
import com.example.uhai_pos_api.Helper.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerTypeServiceImpl implements CustomerTypeService {
    private final CustomerTypeRepo customerTypeRepo;

    @Override
    public ApiResponse getByAccountType(Integer accountTypeId) {
        ApiResponse apiResponse = new ApiResponse();

        try{
            apiResponse.setStatusCode("0");
            apiResponse.setMessage("Customer types fetched successfully");
            apiResponse.setData(customerTypeRepo.getByAccountType(accountTypeId));
        }
        catch(Exception ignored) {}

        return apiResponse;
    }
}
