package com.example.uhai_pos_api.Modules.Sales.Model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemModel {
    private Long cartId;
    private Integer productId;
    private String productName;
    private String productCode;
    private double quantity;
    private double unitPrice;
    private double netUnitPrice;
    private double taxRate;
    private double taxAmount;
    private double discountRate;
    private double discountAmount;
    private double subTotal;
    private double total;
}
