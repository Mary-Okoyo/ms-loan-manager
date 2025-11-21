package com.example.uhai_pos_api.Modules.Sales.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartSummaryModel {
    private Double subTotal;
    private Double taxTotal;
    private Double discountTotal;
    private Integer itemsCount;
    private Double grandTotal;
    private Double loyaltyPointsEarned;
}
