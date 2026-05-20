package com.zikirovamerey.courseplatform.security;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурация Swagger UI с поддержкой JWT.
 * Добавляет кнопку "Authorize" в Swagger UI — можно вставить Bearer токен
 * и Swagger будет шлёт его автоматически во все запросы.
 */
@Configuration
public class ZikirovaMereySwaggerConfig {

    @Bean
    public OpenAPI zikirovaMereyOpenAPI() {
        final String schemeName = "bearerAuth";
        return new OpenAPI()
                .info(new Info()
                        .title("ZikirovaMerey Online Course Platform API")
                        .description("Final exam project — Online Course Platform")
                        .version("1.0.0"))
                .addSecurityItem(new SecurityRequirement().addList(schemeName))
                .components(new Components()
                        .addSecuritySchemes(schemeName,
                                new SecurityScheme()
                                        .name(schemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}
