package com.mobank.accounts.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info().title("Banking Account Management API")
                        .description(getDescription())
                        .contact(new Contact()
                                .name("Smruti Ranjan Nayak")
                                .email("srnayak@gmail.com"))
                        .version("v1"));
    }

    private String getDescription() {
        return """
                This API provides CRUD operations for managing banking accounts, \
                including creation, retrieval, update, and deletion of account information.
                 """;
    }

}
