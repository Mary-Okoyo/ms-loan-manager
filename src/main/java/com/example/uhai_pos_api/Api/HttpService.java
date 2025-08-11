package com.example.uhai_pos_api.Api;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
            Class<T> responseType)
    {

        log.info("url : {}",url);
        log.info("method : {}",method);
        log.info("headers : {}",headers);
        log.info("body : {}",body);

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
            return request
                    .retrieve()
                    .bodyToMono(responseType);
        } else {
            return request
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(BodyInserters.fromValue(body))
                    .retrieve()
                    .bodyToMono(responseType);
        }

    }

}
