package com.example.uhai_pos_api.Modules.Sales.Controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Customer.Dto.CustomerDto;
import com.example.uhai_pos_api.Modules.Sales.Dto.AddToCartRequest;
import com.example.uhai_pos_api.Modules.Sales.Dto.CalcLoyaltyPointsRequest;
import com.example.uhai_pos_api.Modules.Sales.Dto.ProcessSaleRequest;
import com.example.uhai_pos_api.Modules.Sales.Service.SalesService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/sales")
@RequiredArgsConstructor
public class SalesController {

    private final SalesService salesService;

    @GetMapping(path = "initial")
    public ResponseEntity<ApiResponse> getSalesInitialData(
            @RequestParam @Min(value = 1, message = "Pos Account Id must be greater than 0") int posAccountId
    ) {
        return ResponseEntity.ok(salesService.getSalesInitialData(posAccountId));
    }

    @GetMapping(path = "process")
    public ResponseEntity<ApiResponse> processSales(
            @RequestBody ProcessSaleRequest processSaleRequest,
            @RequestParam Integer posAccountId,
            @RequestParam Integer userId
    ) throws Exception {
        return ResponseEntity.ok(salesService.processSales(processSaleRequest, posAccountId, userId));
    }

    @GetMapping(path = "products")
    public ResponseEntity<ApiResponse> searchProductsWithRealTimeStock(
            @RequestParam Integer posAccountId,
            @RequestParam (defaultValue = "1") Integer warehouseId,
            @RequestParam (required = false) String productName,
            @RequestParam (required = false) String productCode,
            @RequestParam (required = false) String categoryName
    ) {
        return ResponseEntity.ok(salesService.searchProducts(posAccountId, warehouseId, productName, productCode, categoryName));
    }

    @PostMapping(path = "cart/add")
    public ResponseEntity<ApiResponse> addToCart(
            @RequestBody @Valid AddToCartRequest addToCartRequest
    ){
        return new ResponseEntity<>(salesService.addToCart(addToCartRequest), HttpStatus.CREATED);
    }

    @PostMapping(path = "calculate-loyalty-points")
    public ResponseEntity<ApiResponse> calculateLoyaltyPoints(
            @RequestBody @Valid CalcLoyaltyPointsRequest calcLoyaltyPointsRequest
            ){
        return ResponseEntity.ok(salesService.calculateLoyaltyPoints(calcLoyaltyPointsRequest));
    }

}
