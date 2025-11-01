package com.example.uhai_pos_api.Modules.Sales.Service;

import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Customer.Dto.CustomerDto;

public interface SalesService{
    void postPointsToLoyalty();

    ApiResponse getSalesInitialData(int posAccountId);
}
