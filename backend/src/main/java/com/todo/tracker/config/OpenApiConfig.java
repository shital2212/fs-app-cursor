package com.todo.tracker.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskTrackerApi() {
        return new OpenAPI().info(new Info()
                .title("Task Tracker API")
                .description("REST API for full-stack task tracker")
                .version("v1")
                .contact(new Contact().name("Task Tracker Team").email("team@tasktracker.local")));
    }
}
