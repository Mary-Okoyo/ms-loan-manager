package com.example.uhai_pos_api.Sales.Dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoyaltySummary {
    Integer groupId;
    Integer nationalId;
    Double totalPoints;

    @Override
    public String toString() {
        return "LoyaltySummary{" +
                "groupId=" + groupId +
                ", nationalId=" + nationalId +
                ", totalPoints=" + totalPoints +
                '}';
    }
}
