package com.example.uhai_pos_api.Components.CustomerType.Service;


import com.example.uhai_pos_api.Helper.ApiResponse;

public interface CustomerTypeService {
    ApiResponse getByAccountType(Integer accountTypeId);
}
