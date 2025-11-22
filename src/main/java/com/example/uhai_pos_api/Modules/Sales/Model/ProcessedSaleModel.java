package com.example.uhai_pos_api.Modules.Sales.Model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProcessedSaleModel {

    private Integer saleId;
    private String referenceNo;
    private BigDecimal grandTotal;
    private BigDecimal paidAmount;
    private Double change;
    private Integer loyaltyPointsEarned;

}
