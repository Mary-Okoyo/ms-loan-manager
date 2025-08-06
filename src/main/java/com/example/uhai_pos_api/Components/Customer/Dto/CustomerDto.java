package com.example.uhai_pos_api.Components.Customer.Dto;


import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonTypeInfo(
        use        = JsonTypeInfo.Id.NAME,
        property   = "customerType"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = StudentDto.class, name = "student"),
        @JsonSubTypes.Type(value = StudentDto.class, name = "villager"),
//        @JsonSubTypes.Type(value = VillagerDto.class, name = "household"),
//        @JsonSubTypes.Type(value = VillagerDto.class, name = "mentor"),
//        @JsonSubTypes.Type(value = VillagerDto.class, name = "operator"),
//        @JsonSubTypes.Type(value = VillagerDto.class, name = "producer"),
//        @JsonSubTypes.Type(value = VillagerDto.class, name = "promoter")
})
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto {
    private Long id;

    @NotBlank(message = "Customer type is required")
    private String customerType;

    @NotNull(message = "Customer type Id is required")
    private Long customerTypeId;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Primary phone is required")
    private String primaryPhone;

    @NotBlank(message = "National Id is required")
    private String nationalId;

    @NotBlank(message = "Country of Origin is required")
    private String countryOfOrigin;

    @NotBlank(message = "County is required")
    private String county;

    @NotBlank(message = "Sub County is required")
    private String subCounty;

    @NotBlank(message = "Ward is required")
    private String ward;

    @NotBlank(message = "Sub Location is required")
    private String subLocation;

    @NotBlank(message = "Village is required")
    private String village;

    @NotBlank(message = "Next of Kin Name is required")
    private String nextOfKinName;

    @NotBlank(message = "Next of Kin Mobile is required")
    private String nextOfKinMobile;

    @NotBlank(message = "Next of Kin Relationship is required")
    private String nextOfKinRelationship;

    private String nationality;

    private int inpl;

    @NotNull(message = "Pos Account Id is required")
    @Min(value = 1, message = "Pos Account Id must be greater than 0")
    private int posAccntId;

    private boolean agreeToTerms;

}
