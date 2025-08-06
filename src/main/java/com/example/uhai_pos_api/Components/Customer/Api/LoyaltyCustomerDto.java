package com.example.uhai_pos_api.Components.Customer.Api;


import com.example.uhai_pos_api.common.Status;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LoyaltyCustomerDto {

    private Long posAccntId;
    private String studentId;
    private String fullName;
    private String email;
    private String primaryPhone;
    private String alternatePhone;
    private Integer universityCode;
    private Integer campusCode;
    private Integer yearOfStudy;
    private String programme;
    private String nationalId;
    private String nextOfKinName;
    private String nextOfKinMobile;
    private String nextOfKinRelationship;
    private Long inpl;
    private Status customerStatus;
    private Integer countryCode;
    private Integer countyCode;
    private Integer constituencyCode;
    private Integer wardCode;
    private Integer locationCode;
    private Integer subLocationCode;
    private Integer villageCode;
    private String memberNo;

}
