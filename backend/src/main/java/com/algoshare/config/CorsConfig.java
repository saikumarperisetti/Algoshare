package com.algoshare.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
//Controls which origins (websites) can talk to the backend
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;


import java.util.List;

@Configuration//Spring boot configuration class
public class CorsConfig {

    @Bean// Tells Spring to load this as part of the app
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of("http://localhost:5173"));//React app
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));//Allow all headers
        config.setAllowCredentials(true);//Allow cookies. <-----Valid in spring boot 3
        config.setMaxAge(3600L);//1 hour

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);//Apply CORS config to all endpoints

        return new CorsFilter(source);


        };
    }
