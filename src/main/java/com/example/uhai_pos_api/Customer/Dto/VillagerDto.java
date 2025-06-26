package com.example.uhai_pos_api.Customer.Dto;

import com.example.uhai_pos_api.HouseholdChild.Dto.HouseholdChildDto;
import lombok.*;

import java.util.ArrayList;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VillagerDto extends CustomerDto{

    private String kraPin;
    private String villageElderName;
    private String villageElderMobileNumber;
    private String assistantChiefName;
    private String assistantChiefMobileNumber;
    private String villageHealthPromoterName;
    private String villageHealthPromoterMobileNumber;
    private String preferredSubLocationHospital;
    private ArrayList<HouseholdChildDto> children;

}
