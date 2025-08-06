package com.example.uhai_pos_api.Components.HouseholdChild.Dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HouseholdChildDto {

    @NotBlank(message = "Full name is required")
    private String fullName;

    //@NotNull(message = "Date of birth is required")
    //@Past(message = "Date of birth must be in the past")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate dob;

    @NotBlank(message = "Grade is required")
    private String grade;

    @NotBlank(message = "Parent National Id is required")
    private String parentNationalId;

}
