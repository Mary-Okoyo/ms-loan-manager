package com.example.uhai_pos_api.Modules.Sales.Model;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CalcLoyaltyPointsModel {
    private double pointEarned;
    private double pointsValue;
    private double totalPointsAfter;
}
