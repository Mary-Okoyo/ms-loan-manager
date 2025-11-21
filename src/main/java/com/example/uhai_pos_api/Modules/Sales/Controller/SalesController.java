package com.example.uhai_pos_api.Modules.Sales.Controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Sales.Dto.AddToCartRequest;
import com.example.uhai_pos_api.Modules.Sales.Dto.CalcLoyaltyPointsRequest;
import com.example.uhai_pos_api.Modules.Sales.Dto.CartItemDto;
import com.example.uhai_pos_api.Modules.Sales.Dto.ProcessSaleRequest;
import com.example.uhai_pos_api.Modules.Sales.Service.SalesService;
import com.example.uhai_pos_api.Security.auth.SecurityUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/sales")
@RequiredArgsConstructor
public class SalesController {

    private final SalesService salesService;

    @GetMapping(path = "initial")
    public ResponseEntity<ApiResponse> getSalesInitialData(
    ) {
        return ResponseEntity.ok(salesService.getSalesInitialData(new SecurityUtil().getAuthPosAccountId()));
    }

//    @GetMapping(path = "process")
//    public ResponseEntity<ApiResponse> processSales(
//            @RequestBody ProcessSaleRequest processSaleRequest,
//            @RequestParam Integer userId
//    ) throws Exception {
//        return ResponseEntity.ok(salesService.processSales(processSaleRequest, new SecurityUtil().getAuthPosAccountId(), userId));
//    }

    @GetMapping(path = "products")
    public ResponseEntity<ApiResponse> searchProductsWithRealTimeStock(
            @RequestParam (required = false, defaultValue = "1") Integer warehouseId,
            @RequestParam String search
    ) {
        return ResponseEntity.ok(salesService.searchProducts(new SecurityUtil().getAuthPosAccountId(), warehouseId, search));
    }

    @PostMapping(path = "cart/add")
    public ResponseEntity<ApiResponse> addToCart(
            @RequestBody @Valid AddToCartRequest addToCartRequest
    ){
        return new ResponseEntity<>(salesService.addToCart(addToCartRequest), HttpStatus.CREATED);
    }

    @PostMapping(path = "cart/summary")
    public ResponseEntity<ApiResponse> getCartSummary(
            @RequestBody @Valid List<CartItemDto> cartItemDtoList,
            @RequestParam Long customerId
    ){
        return ResponseEntity.ok(salesService.getCartSummary(cartItemDtoList, customerId));
    }

//    @PostMapping(path = "calculate-loyalty-points")
//    public ResponseEntity<ApiResponse> calculateLoyaltyPoints(
//            @RequestBody @Valid CalcLoyaltyPointsRequest calcLoyaltyPointsRequest
//    ){
//        return ResponseEntity.ok(salesService.calculateLoyaltyPoints(calcLoyaltyPointsRequest));
//    }

}
