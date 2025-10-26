package com.example.uhai_pos_api.Modules.Sales.Service;

import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Sales.Dto.AddToCartRequest;
import com.example.uhai_pos_api.Modules.Sales.Dto.CalcLoyaltyPointsRequest;
import com.example.uhai_pos_api.Modules.Sales.Dto.ProcessSaleRequest;

public interface SalesService{
    void postPointsToLoyalty();

    ApiResponse getSalesInitialData(int posAccountId);

    ApiResponse searchProducts(Integer posAccountId, Integer warehouseId, String productName, String productCode, String categoryName);

    ApiResponse addToCart(AddToCartRequest addToCartRequest);

    ApiResponse calculateLoyaltyPoints(CalcLoyaltyPointsRequest request);

    ApiResponse processSales(ProcessSaleRequest processSaleRequest, Integer posAccountId, Integer userId) throws Exception;
}
