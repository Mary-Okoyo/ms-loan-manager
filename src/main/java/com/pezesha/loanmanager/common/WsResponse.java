package com.pezesha.loanmanager.common;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WsResponse<T> {

    private WsHeader header;
    private T body;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class WsHeader{
        private String requestRefId;
        private String responseCode;
        private String responseMessage;
        private String customerMessage;
        private String timestamp;
    }

    public WsResponse setApiResponse(String errCode, String responseMessage, String customerMessage, Object body) {
        return WsResponse.builder()
                        .header(
                                WsHeader.builder()
                                        .requestRefId(String.valueOf(System.currentTimeMillis()))
                                        .responseCode(errCode)
                                        .responseMessage(responseMessage)
                                        .customerMessage(customerMessage)
                                        .timestamp(LocalDateTime.now().toString())
                                        .build()
                        )
                        .body(body)
                        .build();
    }

}

