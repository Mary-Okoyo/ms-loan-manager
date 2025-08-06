package com.example.uhai_pos_api.Components.Customer.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto extends CustomerDto {

    @NotBlank(message = "Student Id is required")
    private String studentId;

    @NotBlank(message = "University name is required")
    private String universityName;

    @NotBlank(message = "Alternate phone is required")
    private String alternatePhone;

    @NotBlank(message = "Campus is required")
    private String campus;

    @NotNull(message = "Year of study is required")
    @Min(value = 1, message = "Year of study must be greater than 0")
    private Integer yearOfStudy;

    @NotBlank(message = "Programme is required")
    private String programme;

}
