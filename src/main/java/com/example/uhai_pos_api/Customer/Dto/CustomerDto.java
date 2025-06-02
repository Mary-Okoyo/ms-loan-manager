package com.example.uhai_pos_api.Customer.Dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "customerType"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = StudentDto.class, name = "student"),
        @JsonSubTypes.Type(value = VillagerDto.class, name = "villager")
})
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto {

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

}
