package com.example.uhai_pos_api.Components.Customer.Dto;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VillagerDto extends CustomerDto{

    @NotBlank(message = "Kra Pin is required")
    private String kraPin;

    @NotBlank(message = "Village Elder Name is required")
    private String villageElderName;

    @NotBlank(message = "Village Elder Mobile Number is required")
    private String villageElderMobileNumber;

    @NotBlank(message = "Assistant Chief Name is required")
    private String assistantChiefName;

    @NotBlank(message = "Assistant Chief Mobile Number is required")
    private String assistantChiefMobileNumber;

    @NotBlank(message = "Village Health Promoter Name is required")
    private String villageHealthPromoterName;

    @NotBlank(message = "Village Health Promoter Mobile Number is required")
    private String villageHealthPromoterMobileNumber;

    @NotBlank(message = "Preferred Sub Location Hospital is required")
    private String preferredSubLocationHospital;

}
