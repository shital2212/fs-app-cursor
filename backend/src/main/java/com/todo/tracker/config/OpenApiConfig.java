package com.todo.tracker.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskTrackerApi() {
        return new OpenAPI()
                .components(new Components().addSecuritySchemes(
                        "bearer-jwt",
                        new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Obtain a token from POST /api/auth/login or /api/auth/register")))
                .info(new Info()
                        .title("Task Tracker API")
                        .description(
                                "REST API for the task tracker. Task routes require a Bearer JWT; use /api/auth/register or /api/auth/login.")
                        .version("v1")
                        .contact(new Contact().name("Task Tracker Team").email("team@tasktracker.local")));
    }
}
