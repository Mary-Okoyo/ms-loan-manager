package com.example.uhai_pos_api.utils.api;

import org.springframework.http.HttpHeaders;

import java.util.Map;
import java.util.UUID;

public class RequestHeaders {

    public static Map<String, String> loyalty = Map.of(
            HttpHeaders.CONTENT_TYPE, "application/json",
            "x-messageId", "AAASSSSKKKKK",
            "x-correlation-conversationid", String.valueOf(UUID.randomUUID()),
            "source-system", "uhai-pos-service",
            "target-system", "uhai-loyalty-service"
    );

}
