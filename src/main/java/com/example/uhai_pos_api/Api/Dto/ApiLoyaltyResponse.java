package com.example.uhai_pos_api.Api.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiLoyaltyResponse {
    private LocalDateTime timestamp;
    private String message;
    private int code;
    private Object body;
}
