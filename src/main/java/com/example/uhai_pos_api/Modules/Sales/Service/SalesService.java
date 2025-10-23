package com.example.uhai_pos_api.Modules.Sales.Service;

import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Sales.Dto.ProcessSaleRequest;

public interface SalesService{
    void postPointsToLoyalty();

    ApiResponse getSalesInitialData(int posAccountId);

    ApiResponse processSales(ProcessSaleRequest processSaleRequest, Integer posAccountId, Integer userId) throws Exception;
}
