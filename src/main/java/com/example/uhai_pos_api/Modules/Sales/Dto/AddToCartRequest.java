package com.example.uhai_pos_api.Modules.Sales.Dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddToCartRequest {
    @NotNull(message = "Product Id is required")
    @Min(value = 1, message = "Product Id must be at least 1")
    private Integer productId;

    @NotNull(message = "Quantity is required")
    @DecimalMin(value = "0.001", message = "Quantity must be at least 0.001")
    private Double quantity;

    @NotNull(message = "Customer Id is required")
    @Min(value = 1, message = "Customer Id must be greater than 0")
    private Long customerId;

    @NotNull(message = "Warehouse Id is required")
    @Min(value = 1, message = "Warehouse Id must be greater than 0")
    private Integer warehouseId;
}
