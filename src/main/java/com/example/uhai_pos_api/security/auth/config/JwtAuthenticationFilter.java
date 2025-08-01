//package com.example.uhai_pos_api.security.auth.config;
//
//
//import com.example.uhai_pos_api.security.auth.service.JwtService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.ReactiveSecurityContextHolder;
//import org.springframework.util.StringUtils;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.server.WebFilter;
//import org.springframework.web.server.WebFilterChain;
//import reactor.core.publisher.Mono;
//import java.util.Collections;
//
//@RequiredArgsConstructor
//public class JwtAuthenticationFilter implements WebFilter {
//
//    private final JwtService jwtService;
//
//    @Override
//    //exchange => provides access http request and response objects
//    //chain => allows requests to continue to the ext filter and chain
//    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//        String token = extractToken(exchange);
//
//        if(token == null) return chain.filter(exchange);
//
//        return validateToken(token)
//                .flatMap(isValid -> isValid
//                        ? authenticateAndContinue(token, exchange, chain)
//                        : handleInvalidToken(exchange));
//    }
//
//    private String extractToken(ServerWebExchange exchange){
//        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
//        if(StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")){
//            return authHeader.substring(7).trim();
//        }
//        return null;
//    }
//
//    private Mono<Boolean> validateToken(String token){
//        return jwtService.validateJwt(token);
//    }
//
//    private Mono<Void> authenticateAndContinue(String token, ServerWebExchange exchange, WebFilterChain chain){
//        return Mono.just(jwtService.extractTokenSubject(token))
//                .flatMap(subject -> {
//                    Authentication authentication = new UsernamePasswordAuthenticationToken(subject, null, Collections.emptyList());
//
//                    return chain
//                            .filter(exchange)
//                            .contextWrite(ReactiveSecurityContextHolder.withAuthentication(authentication));
//                });
//    }
//
//    private Mono<Void> handleInvalidToken(ServerWebExchange exchange){
//        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//        return exchange.getResponse().setComplete();
//    }
//
//}



package com.example.uhai_pos_api.Security.auth.config;

import com.example.uhai_pos_api.Security.auth.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        final String token;
        final String username;

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        token = authHeader.substring(7);
        username = jwtService.extractTokenSubject(token); // usually the username or email

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            if (jwtService.validateJwt(token)) {
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                null // or user roles from DB
                        );

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }

}

