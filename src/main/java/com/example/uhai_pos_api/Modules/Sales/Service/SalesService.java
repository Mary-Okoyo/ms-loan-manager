package com.example.uhai_pos_api.Modules.Sales.Service;

import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Sales.Dto.AddToCartRequest;
import com.example.uhai_pos_api.Modules.Sales.Dto.CalcLoyaltyPointsRequest;
import com.example.uhai_pos_api.Modules.Sales.Dto.CartItemDto;
import com.example.uhai_pos_api.Modules.Sales.Dto.ProcessSaleRequest;

import java.util.List;

public interface SalesService{
    void postPointsToLoyalty();

    ApiResponse getSalesInitialData(int posAccountId);

    ApiResponse searchProducts(Integer posAccountId, Integer warehouseId, String search);

    ApiResponse addToCart(AddToCartRequest addToCartRequest);

    ApiResponse getCartSummary(List<CartItemDto> cartItemDtoList, Long customerId);

    ApiResponse getCustomerDetails(Long customerId);

    //ApiResponse calculateLoyaltyPoints(CalcLoyaltyPointsRequest request);

    //ApiResponse processSales(ProcessSaleRequest processSaleRequest, Integer posAccountId, Integer userId) throws Exception;
}
