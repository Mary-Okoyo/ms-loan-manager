package com.example.uhai_pos_api.Modules.Sales.Model;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductPricingModel {
    private double unitPrice;
    private double netUnitPrice;
    private double taxRate;
    private double taxAmount;
    private double discountRate;
    private double discountAmount;
    private double subTotal;
    private double total;
}
