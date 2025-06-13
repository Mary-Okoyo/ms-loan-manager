package com.example.uhai_pos_api.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // Allow all origins

        config.setAllowedOrigins(Arrays.asList(
                "http://localhost:3000",
                "http://localhost:8080",// Local frontend
                "https://villagecan-api-production.up.railway.app"// Railway domain
        ));

        config.addAllowedOriginPattern("*"); // Use `addAllowedOriginPattern` for wildcard support
        config.addAllowedHeader("*");       // Allow all headers
        config.addAllowedMethod("*");       // Allow all HTTP methods
        config.setAllowCredentials(true);   // Allow cookies or credentials

        // Apply the configuration to all paths
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }


    }






