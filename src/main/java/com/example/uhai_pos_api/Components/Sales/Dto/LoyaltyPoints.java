package com.example.uhai_pos_api.Components.Sales.Dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoyaltyPoints {

    String loyaltyType;
    Integer groupId;
    Integer nationalId;
    Double totalPoints;
    String description;

    @Override
    public String toString() {
        return "LoyaltyPoints{" +
                ", loyaltyType=" + loyaltyType +
                ", groupId=" + groupId +
                ", nationalId=" + nationalId +
                ", totalPoints=" + totalPoints +
                ", description=" + description +
                '}';
    }
}
