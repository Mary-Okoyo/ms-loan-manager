package com.example.uhai_pos_api.utils.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class HttpService {

    private final WebClient webClient;

    public <T> Mono<T> sendRequest(
            String url,
            HttpMethod method,
            Map<String, String> headers,
            Object body,
            Class<T> responseType) {
        log.error("url : {}",url);
        log.error("method : {}",method);
        log.error("headers : {}",headers);
        log.error("body : {}",body);
        WebClient.RequestBodySpec request = webClient
                .method(method)
                .uri(url)
                .headers(httpHeaders -> {
                    if (headers != null) {
                        headers.forEach(httpHeaders::add);
                    }
                })
                .accept(MediaType.APPLICATION_JSON);

        if (method == HttpMethod.GET || method == HttpMethod.DELETE) {
            return request.retrieve().bodyToMono(responseType);
        } else {
            return request
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(BodyInserters.fromValue(body))
                    .retrieve()
                    .bodyToMono(responseType);
        }
    }
}
