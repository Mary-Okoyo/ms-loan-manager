package com.example.uhai_pos_api.Helper;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse<T> {
    private String statusCode;
    private String message;
    private T data;
}
