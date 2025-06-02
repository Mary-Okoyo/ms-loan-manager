package com.example.uhai_pos_api.Customer.Dto;

import lombok.*;


@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto extends CustomerDto {

    private String studentId;
    private String universityName;
    private String alternatePhone;
    private String campus;
    private Integer yearOfStudy;
    private String programme;

}
