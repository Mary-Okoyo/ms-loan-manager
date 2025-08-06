package com.example.uhai_pos_api.Components.Customer.Model;

import com.example.uhai_pos_api.Components.HouseholdChild.Model.HouseholdChildModel;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Setter
@Getter
//@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class CustomerModel {

    private String customerType;
    private Long id;
    private String fullName;
    private String email;
    private String primaryPhone;
    private String nationalId;
    private String countryOfOrigin;
    private String county;
    private String subCounty;
    private String ward;
    private String subLocation;
    private String village;
    private String nextOfKinName;
    private String nextOfKinMobile;
    private String nextOfKinRelationship;
    private String nationality;
    private int inpl;
    private int posAccntId;
    private String studentId;
    private String universityName;
    private String alternatePhone;
    private String campus;
    private Integer yearOfStudy;
    private String programme;
    private String kraPin;
    private String villageElderName;
    private String villageElderMobileNumber;
    private String assistantChiefName;
    private String assistantChiefMobileNumber;
    private String villageHealthPromoterName;
    private String villageHealthPromoterMobileNumber;
    private String preferredSubLocationHospital;
    private Integer isActive;
    private String memberNo;
    private boolean agreeToTerms;
    private List<HouseholdChildModel> householdChildren;

}
