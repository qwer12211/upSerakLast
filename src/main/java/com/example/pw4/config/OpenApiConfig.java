package com.example.pw4.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

        @Bean
        public OpenAPI customOpenAPI() {
                return new OpenAPI()
                                .openapi("3.0.1")
                                .info(new Info()
                                                .title("TechStore API")
                                                .description("REST API для интернет-магазина бытовой техники TechStore. Предоставляет доступ к данным о товарах, категориях, брендах, заказах, корзинах, спецификациях и других ключевых сущностях магазина.")
                                                .contact(new Contact()
                                                                .name("TechStore Team")
                                                                .email("")
                                                                .url("https://techstore.example.com"))
                                                .license(new License()
                                                                .name("MIT License")
                                                                .url("https://opensource.org/licenses/MIT")))
                                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
                                .components(new io.swagger.v3.oas.models.Components()
                                                .addSecuritySchemes("Bearer Authentication",
                                                                new SecurityScheme()
                                                                                .type(SecurityScheme.Type.HTTP)
                                                                                .scheme("bearer")
                                                                                .bearerFormat("JWT")
                                                                                .description("Введите JWT токен для авторизации")));
        }
}
