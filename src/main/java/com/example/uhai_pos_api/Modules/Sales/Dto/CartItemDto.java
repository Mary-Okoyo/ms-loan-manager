package com.example.uhai_pos_api.Modules.Sales.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemDto {
    private Double quantity;
    private Double subTotal;
    private Double taxAmount;
    private Double discountAmount;
}
