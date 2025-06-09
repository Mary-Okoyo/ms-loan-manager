//package com.example.uhai_pos_api.exceptions;
//
//
//import com.example.uhai_pos_api.authentication.response.CustomErrorResponse;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//import java.util.Map;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//    @ExceptionHandler(RecyclingCoreAPIAuthenticationHandler.class)
//    public Mono<ResponseEntity<CustomErrorResponse>> handleAuthenticationException(Map<String, String> headers, RecyclingCoreAPIAuthenticationHandler ex,
//                                                                                   ServerWebExchange exchange) {
//        CustomErrorResponse response = new CustomErrorResponse();
//        response.setErrorMessage("Unauthorized: " + ex.getMessage());
//
//        return Mono.just(
//                ResponseEntity
//                        .status(HttpStatus.UNAUTHORIZED)
//                        .body(response)
//        );
//    }
//}
