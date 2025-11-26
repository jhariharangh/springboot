package com.example.demo.controller;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ApiVersionConfig implements WebMvcConfigurer {

    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {
        // Choose ONE of these depending on how you want to send the version:

        // 1. From a header:  X-API-Version: 1
        configurer.useRequestHeader("X-API-Version");

        // 2. OR from a query param:  ?version=1
        // configurer.useQueryParam("version");

        // 3. OR from a path segment: e.g. /v1/users
        // configurer.usePathSegment(1);
    }
}

