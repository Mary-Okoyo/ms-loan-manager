package com.example.uhai_pos_api.Components.Sales.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoyaltyEntries {
    private List<LoyaltyPoints> entries;

    @Override
    public String toString() {
        return "LoyaltyEntries{" +
                "entries=" + entries +
                '}';
    }
}
