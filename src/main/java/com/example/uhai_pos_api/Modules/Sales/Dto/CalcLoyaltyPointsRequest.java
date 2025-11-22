package com.example.uhai_pos_api.Modules.Sales.Dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CalcLoyaltyPointsRequest {
    @NotNull(message = "Grand Total is required")
    private Double grandTotal;

    @NotNull(message = "Customer Id is required")
    @Min(value = 1, message = "Customer Id must be greater than 0")
    private Long customerId;
}
