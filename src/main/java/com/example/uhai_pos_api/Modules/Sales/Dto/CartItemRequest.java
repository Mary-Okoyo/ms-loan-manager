package com.example.uhai_pos_api.Modules.Sales.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemRequest {
    private Integer quantity;
    private Double subTotal;
    private Double taxAmount;
    private Double discountAmount;
    private Integer productId;
    private BigDecimal netUnitPrice;
    private BigDecimal taxRate;
    private BigDecimal total;
}
